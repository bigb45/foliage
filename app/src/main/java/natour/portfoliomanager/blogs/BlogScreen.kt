package natour.portfoliomanager.blogs

import android.os.Build
import android.os.Build.VERSION_CODES.O
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Contextual
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlogScreen(modifier: Modifier = Modifier, blog: Blog, onBackPressed: () -> Unit) {
//    Text(
//        blog.title,
//        style = TextStyle(
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold,
//        ),
//    )
//
//    Text(
//        blog.subtitle,
//        style = TextStyle(
//            fontSize = 16.sp,
//            fontWeight = FontWeight.Bold,
//        ),
//    )
//
//    Spacer(modifier = Modifier.height(10.dp))
//    Text(
//        blog.content,
//    )
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(blog.title, overflow = TextOverflow.Ellipsis)
            }, navigationIcon = {
                IconButton(onClick = {
                    onBackPressed()
                }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "back")
                }
            }, actions = {
                BlogItemActions()

            })
        }) { internalPadding ->
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(internalPadding)
                .padding(horizontal = 16.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    blog.subtitle,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    if (blog.isPublic) {
                        Icon(Icons.Default.Public, "public")
                    }
                    if (blog.isPinned) {
                        Icon(Icons.Default.PushPin, "pinned")
                    }
                }

            }
            Text(blog.content)
        }
    }
}



@RequiresApi(O)
@Serializable
data class Blog(
    val title: String = "default",
    val subtitle: String = "default",
    @Serializable(with = LocalDateTimeSerializer::class)
    val publishDate: LocalDateTime = LocalDateTime.now(),
    val content: String = "default",
    var isPinned: Boolean = false,
    var isPublic: Boolean = false,
)


@OptIn(ExperimentalSerializationApi::class)
@Serializer(forClass = LocalDateTime::class)
@RequiresApi(O)
object LocalDateTimeSerializer : KSerializer<LocalDateTime> {
    val formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME

    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("LocalDateTime", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: LocalDateTime) {
        encoder.encodeString(formatter.format(value))
    }

    override fun deserialize(decoder: Decoder): LocalDateTime {
        return LocalDateTime.parse(decoder.decodeString())
    }
}

