package com.example.eshop.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eshop.AppUtil
import com.example.eshop.GlobalNavigation
import com.example.eshop.components.CartItemView
import com.example.eshop.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore

@Composable
fun CartPage(modifier: Modifier = Modifier) {

    val userModel = remember {
        mutableStateOf(UserModel())
    }

    DisposableEffect(Unit) {
        var listner = Firebase.firestore.collection("users")
                .document(FirebaseAuth.getInstance().currentUser?.uid!!)
                .addSnapshotListener { it, _ ->
                    if (it != null) {
                        val result = it.toObject(UserModel::class.java)
                        if (result != null) {
                            userModel.value = result
                        }
                    }
                }
        onDispose {
            listner.remove()
        }
    }

//    LaunchedEffect(Unit) {
//        Firebase.firestore.collection("users")
//            .document(FirebaseAuth.getInstance().currentUser?.uid!!)
//            .get().addOnCompleteListener {
//                if (it.isSuccessful) {
//                    val result = it.result.toObject(UserModel::class.java)
//                    if (result != null) {
//                        userModel.value = result
//                    }
//                }
//            }
//    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Your Cart", style = TextStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        )

        if(userModel.value.cartItems.isNotEmpty()){
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(userModel.value.cartItems.toList(), key = { it.first }) { (productId, qty) ->
                    CartItemView(productId = productId, qty = qty)
                }
            }

            Button(
                onClick = {
                    GlobalNavigation.navController.navigate("checkout")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(text = "Checkout", fontSize = 16.sp)
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "No items in cart", fontSize = 32.sp)
            }
        }

    }
}