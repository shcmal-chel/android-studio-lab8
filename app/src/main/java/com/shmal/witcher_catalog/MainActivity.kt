package com.shmal.witcher_catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shmal.witcher_catalog.data.Datasource
import com.shmal.witcher_catalog.model.Witcher
import com.shmal.witcher_catalog.ui.theme.Witcher_CatalogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Witcher_CatalogTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WitcherCatalogApp()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Witcher_CatalogTheme {
        Greeting("Android")
    }
}

@Composable
fun WitcherCard(witcher: Witcher, modifier: Modifier = Modifier){
    Card(modifier = modifier){
        Column {
            Image(
                painter = painterResource(witcher.imageResourceId),
                contentDescription = stringResource(witcher.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(witcher.descriptionResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(witcher.descriptionResourceId),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun WitcherList(witcherList: List<Witcher>, modifier: Modifier = Modifier){
    LazyColumn(modifier = modifier) {
        items(witcherList) { witcher ->
            WitcherCard(
                witcher = witcher,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun WitcherCatalogApp(){
    WitcherList(
        witcherList = Datasource().loadWitcherList()
    )
}

@Preview(showBackground = true)
@Composable
private fun WitcherCardPreview(){
    Witcher_CatalogTheme {
        WitcherCard(
            Witcher(
                R.string.witcher1,
                R.string.witcher1_description,
                R.drawable.witcher1
            )
        )
    }
}