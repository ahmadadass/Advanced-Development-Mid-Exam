package com.ucas.advanceddevelopmentmidexam.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ucas.advanceddevelopmentmidexam.R
import com.ucas.advanceddevelopmentmidexam.ui.theme.AppBackground
import com.ucas.advanceddevelopmentmidexam.ui.theme.MainText
import com.ucas.advanceddevelopmentmidexam.ui.theme.SecondaryText

data class OrderItem(
    val name: String,
    val price: String,
    val quantity: String,
    val rating: String
)

@Composable
fun OrderScreen() {
    val orders = List(5) { index ->
        OrderItem(
            name = "Beef Burger",
            price = "5.3 $",
            quantity = "1 pcs",
            rating = if (index == 0) "not rated" else "4.5"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .safeDrawingPadding()
            .padding(20.dp)
    ) {
        Text(
            text = "Order Items",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = MainText,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = "My Order",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MainText
        )

        Spacer(Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(orders) { order ->
                OrderItemCard(order)
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Address",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MainText
        )

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFB3B3B3)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Current Location",
                    fontSize = 17.sp,
                    color = MainText
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "Palestine, Gaza, Yafa ST 3113 / 2A",
                    color = Color(0xFF0051FF),
                    fontSize = 14.sp
                )
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun OrderItemCard(order: OrderItem) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(R.drawable.burger),
                contentDescription = order.name,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
            )

            Spacer(Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = order.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Medium,
                    color = MainText
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = order.price,
                    fontSize = 14.sp,
                    color = MainText
                )
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = order.quantity,
                    fontSize = 16.sp,
                    color = MainText
                )

                Spacer(Modifier.height(4.dp))

                if (order.rating == "not rated") {
                    Text(
                        text = order.rating,
                        color = Color(0xFF6495ED),
                        fontSize = 14.sp
                    )
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "★",
                            fontSize = 22.sp,
                            color = Color(0xFFF5B642)
                        )

                        Text(
                            text = order.rating,
                            fontSize = 14.sp,
                            color = MainText
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderScreenPreview() {
    OrderScreen()
}