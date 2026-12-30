package eu.kanade.presentation.library.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import mihon.app.di.appGraph
import mihon.core.navigation.LocalNavigator
import mihon.core.navigation.MangaRoute
import mihon.domain.extension.model.ContentWarning
import mihon.domain.manga.model.toDomainManga
import tachiyomi.domain.manga.model.Manga
import tachiyomi.domain.source.model.legacyLang

private var cache by mutableStateOf<List<Pair<Manga, String>>>(emptyList())
private val lock = Mutex()

@Composable
internal fun RecommendationBanner() {
    val graph = LocalContext.current.appGraph
    val navigator = LocalNavigator.current
    var loading by remember { mutableStateOf(cache.isEmpty()) }
    LaunchedEffect(Unit) {
        lock.withLock {
            if (cache.isNotEmpty()) return@withLock
            val langs = graph.sourcePreferences.enabledLanguages.get()
            val disabled = graph.sourcePreferences.disabledSources.get()
            val sources = graph.extensionManager.loadedExtensionsFlow.first()
                .filter { it.contentWarning != ContentWarning.NSFW }
                .flatMap { it.sources }
                .filter { it.legacyLang in langs && it.id.toString() !in disabled }
                .shuffled()
                .take(5)
            cache = coroutineScope {
                sources.map { source ->
                    async(Dispatchers.IO) {
                        try {
                            withTimeoutOrNull(15_000) {
                                val found = source.getPopularManga(1).mangas.shuffled().take(2)
                                graph.networkToLocalManga(found.map { it.toDomainManga(source.id) })
                                    .map { it to source.name }
                            }.orEmpty()
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Throwable) {
                            emptyList()
                        }
                    }
                }.awaitAll().flatten().shuffled()
            }
        }
        loading = false
    }

    val items = cache
    val pager = rememberPagerState { items.size }
    LaunchedEffect(items.size) {
        while (items.size > 1) {
            delay(4_000)
            if (!pager.isScrollInProgress) pager.animateScrollToPage((pager.currentPage + 1) % items.size)
        }
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer),
        contentAlignment = Alignment.Center,
    ) {
        if (items.isEmpty()) {
            Text(if (loading) "Mencari rekomendasi…" else "Rekomendasi belum tersedia. Periksa ekstensi dan internet.")
        }
        HorizontalPager(state = pager) { page ->
            val (manga, sourceName) = items[page]
            Box(Modifier.fillMaxSize().clickable { navigator.push(MangaRoute(manga.id)) }) {
                AsyncImage(manga, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.7f)))
                Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        manga,
                        null,
                        Modifier.width(108.dp).fillMaxHeight().clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop,
                    )
                    Column(Modifier.padding(start = 14.dp)) {
                        Text("Rekomendasi", color = Color(0xFFFFC857), style = MaterialTheme.typography.labelMedium)
                        Text(
                            manga.title,
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(sourceName, color = Color.LightGray, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
