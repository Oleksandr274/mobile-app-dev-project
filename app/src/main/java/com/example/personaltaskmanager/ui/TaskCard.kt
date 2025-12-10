package com.example.personaltaskmanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Composable
//fun TaskCard() {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(8.dp),
//        shape = RoundedCornerShape(12.dp),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
//        colors = CardDefaults.cardColors(containerColor = Color.White),
//        border = CardDefaults.outlinedCardBorder(true).copy(
//            width = 1.dp
//        )
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp)
//        ) {
//            // Priority Indicator
//            Box(
//                modifier = Modifier
//                    .width(4.dp)
//                    .fillMaxHeight()
//                    .background(Color(0xFF4CAF50)) // Example color, replace with dynamic color based on priority
//                    .padding(end = 12.dp) // This padding is applied *after* the Box, effectively becoming margin
//            )
//            Spacer(modifier = Modifier.width(12.dp)) // Equivalent to android:layout_marginEnd="12dp"
//
//            // Task Content
//            Column(
//                modifier = Modifier.weight(1f)
//            ) {
//                Text(
//                    text = "Task Title",
//                    fontSize = 18.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color.Black
//                )
//
//                Spacer(modifier = Modifier.height(4.dp))
//
//                Text(
//                    text = "Task Description",
//                    fontSize = 14.sp,
//                    color = Color(0xFF666666)
//                )
//
//                Spacer(modifier = Modifier.height(8.dp))
//
//                Row(
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    // Assuming @drawable/priority_gb and @drawable/status_bg are simply background colors with rounded corners
//                    // For more complex drawables, you'd need custom Composables or Image/Icon
//                    Text(
//                        text = "Low",
//                        fontSize = 12.sp,
//                        color = Color.White,
//                        modifier = Modifier
//                            .background(
//                                color = Color.Gray, // Replace with actual priority_gb color
//                                shape = RoundedCornerShape(4.dp) // Example, adjust corner radius
//                            )
//                            .padding(horizontal = 8.dp, vertical = 4.dp)
//                    )
//
//                    Spacer(modifier = Modifier.width(8.dp))
//
//                    Text(
//                        text = "Pending",
//                        fontSize = 12.sp,
//                        color = Color.White,
//                        modifier = Modifier
//                            .background(
//                                color = Color.Blue, // Replace with actual status_bg color
//                                shape = RoundedCornerShape(4.dp) // Example, adjust corner radius
//                            )
//                            .padding(horizontal = 8.dp, vertical = 4.dp)
//                    )
//                }
//            }
//        }
//    }
//}
