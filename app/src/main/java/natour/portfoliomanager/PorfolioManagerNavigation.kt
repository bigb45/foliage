package natour.portfoliomanager

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.savedstate.SavedState
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import natour.portfoliomanager.blogs.Blog
import natour.portfoliomanager.blogs.BlogItemActions
import natour.portfoliomanager.blogs.BlogScreen
import natour.portfoliomanager.home.HomeScreen
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment
import java.time.LocalDateTime
import java.util.Date
import kotlin.reflect.typeOf

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PortfolioManagerNavigation(modifier: Modifier = Modifier) {
    val portfolioNavController = rememberNavController()

    NavHost(
        startDestination = HomeScreenRoute, navController = portfolioNavController
    ) {

        composable<HomeScreenRoute> {
            HomeScreen {
                portfolioNavController.navigate(
                    BlogDetailsRoute(
                        blog = Blog(
                            title = "title",
                            subtitle = "subtitle",
                            publishDate = LocalDateTime.now(),
                            content = "Blog content is very large",
                            isPinned = false,
                            isPublic = true,
                        )
                    )
                )
            }
        }

        composable<BlogDetailsRoute>(
            typeMap = mapOf(typeOf<Blog>() to blogParameterType)
        ) {
            val args = it.toRoute<BlogDetailsRoute>(

            )
            val blog = args.blog
            BlogScreen(modifier = Modifier, blog = blog, {portfolioNavController.navigateUp()})
        }

    }
}

@Serializable
object HomeScreenRoute

@Serializable
data class BlogDetailsRoute(
    val blog: Blog
)



internal val blogParameterType = object : NavType<Blog>(
    isNullableAllowed = false
) {


    override fun put(bundle: SavedState, key: String, value: Blog) {
        bundle.putString(key, serializeAsValue(value))
    }

    override fun get(bundle: SavedState, key: String): Blog? {
        return bundle.getString(key)?.let { parseValue(it) }
    }

    override fun parseValue(value: String): Blog = Json.decodeFromString(value)

    override fun serializeAsValue(blog: Blog): String = Json.encodeToString(blog)
}