package natour.portfoliomanager.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import natour.portfoliomanager.blogs.Blog
import natour.portfoliomanager.blogs.BlogList

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(modifier: Modifier = Modifier, onButtonClick: () -> Unit) {
    Scaffold(modifier = modifier) { internalPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(internalPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val blogs = listOf(
                Blog(),
                Blog(),
                Blog(),

                )
            BlogList(
                blogs = blogs,
                onBlogClicked = {
                    onButtonClick()
                }
            )
//            Text("This is the home screen")
//
//            Button(
//                onClick = {
//                    onButtonClick()
//                }
//            ) {
//                Text("Go to blog details")
//            }
        }
    }
}