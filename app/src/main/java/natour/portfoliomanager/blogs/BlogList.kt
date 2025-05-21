package natour.portfoliomanager.blogs

import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializer
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Date

@Composable
fun BlogList(modifier: Modifier = Modifier, blogs: List<Blog>, onBlogClicked: (Blog) -> Unit) {
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(blogs.size) { index ->
            val blog = blogs[index]
            BlogItem(
                modifier = Modifier,
                index = index,
               blog = blog,
                onBlogClicked = onBlogClicked
            )
        }
    }
}


@Composable
fun BlogItem(
    index: Int,
    modifier: Modifier = Modifier,
    blog: Blog,
    onBlogClicked: (Blog) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(horizontal = 8.dp)
            .background(Color.White)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.surfaceDim,
                RoundedCornerShape(size = 8.dp)
            )
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                onBlogClicked(blog)
            }
            .padding(horizontal = 16.dp, vertical = 8.dp)


    ) {
        BlogTextContent(Modifier.weight(1f), index, blog.title, blog.subtitle, publishDate = blog.publishDate)
        BlogItemActions()

    }
}


@Composable
fun BlogTextContent(
    modifier: Modifier = Modifier,
    index: Int,
    blogTitle: String,
    blogSubtitle: String,
    publishDate: LocalDateTime
) {
    Column(
        modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            "$index $blogTitle", style = TextStyle(
                fontSize = 18.sp, fontWeight = FontWeight.SemiBold
            )
        )
        Text(
            "published on ${publishDate}",
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Thin,
                color = MaterialTheme.colorScheme.outline
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,

            )

        Text(
            blogSubtitle, style = TextStyle(
                fontSize = 16.sp,

                )
        )
    }
}


@Composable
fun BlogItemActions(modifier: Modifier = Modifier) {
    var isContextMenuVisible by rememberSaveable {
        mutableStateOf(false)
    }

    Box {
        IconButton(
            onClick = {
                Log.d("TAG", "BlogItem: ")
                isContextMenuVisible = true
            }) {
            Icon(Icons.Default.MoreVert, null)
        }

        DropdownMenu(
            expanded = isContextMenuVisible, onDismissRequest = {
                isContextMenuVisible = false
            }) {
            repeat(4) { index ->
                DropdownMenuItem(
                    onClick = {
                        isContextMenuVisible = false
                    },
                    text = { Text("hello") },

                    )
            }
        }

    }
}

//@Preview
//@Composable
//private fun BlogListPreview() {
//    BlogList()
//}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun BlogItemPreview() {
    BlogItem(
        index = 1,
        blog = Blog(
            title = "Preview title",
            subtitle = "Preview subtitle",
            publishDate = LocalDateTime.now(),
            content = "Preview content",
            isPinned = false,
            isPublic = true,
        ) ,
            onBlogClicked = {

            }
    )
}
