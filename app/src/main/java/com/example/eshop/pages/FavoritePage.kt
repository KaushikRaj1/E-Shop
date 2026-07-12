package com.example.eshop.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eshop.AppUtil
import com.example.eshop.components.ProductItemView
import com.example.eshop.model.ProductModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun FavoritePage(modifier: Modifier = Modifier) {
    val productsList = remember {
        mutableStateOf<List<ProductModel>>(emptyList())
    }

    var context = LocalContext.current

    fun loadFavorites() {
        val favList = AppUtil.getFavoriteList(context)

        if (favList.isEmpty()) {
            productsList.value = emptyList()
            return
        }

        Firebase.firestore.collection("data")
            .document("stock")
            .collection("products")
            .whereIn("id", favList.toList())
            .get()
            .addOnSuccessListener { result ->

                productsList.value =
                    result.documents.mapNotNull {
                        it.toObject(ProductModel::class.java)
                    }
            }
    }

    LaunchedEffect(Unit) {
        loadFavorites()
    }

//    LaunchedEffect(Unit) {
//        val favList = AppUtil.getFavoriteList(context)
//        if(favList.isEmpty()){
//            productsList.value = emptyList()
//        } else {
//            Firebase.firestore.collection("data").document("stock")
//                .collection("products")
//                .whereIn("id", favList.toList())
//                .get().addOnCompleteListener() {
//                    if (it.isSuccessful) {
//                        val resultList = it.result.documents.mapNotNull { doc ->
//                            doc.toObject(ProductModel::class.java)
//                        }
//                        productsList.value = resultList
//                    }
//                }
//        }
//
//    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp)
    ) {
        Text(
            text = "Your Favourite", style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier = Modifier.padding(10.dp))

        if (productsList.value.isNotEmpty()) {
            LazyColumn {
                items(productsList.value.chunked(2)) { rowItems ->
                    Row() {
                        rowItems.forEach {
                            ProductItemView(
                                product = it,
                                modifier = Modifier.weight(1f),
                                onFavoriteChanged = {
                                    loadFavorites()
                                })
                        }

                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "No items in favorite", fontSize = 32.sp)
            }
        }


    }
}