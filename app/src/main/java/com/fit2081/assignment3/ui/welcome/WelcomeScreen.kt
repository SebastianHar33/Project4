package com.fit2081.assignment3.ui.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit2081.assignment3.R

/**
 * Shows the NutriTrack welcome screen.
 *
 * Includes the app logo, a short disclaimer,
 * and a “Get Started” button to proceed.
 *
 * @param onContinue Invoked when the user taps
 *        the “Get Started” button.
 */
@Composable
fun WelcomeScreen(
    onContinue: () -> Unit
) {
    Column(
        modifier            = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter            = painterResource(id = R.drawable.nutritrack_logo),
            contentDescription = "NutriTrack Logo",
            modifier           = Modifier.size(120.dp)
        )
        Spacer(Modifier.height(16.dp))

        Text(
            text      = "NutriTrack",
            fontSize  = 28.sp,
            fontWeight= FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))

        Text(
            text      = "This app provides general health and nutrition information for educational purposes only. It is not intended as medical advice, diagnosis, or treatment. Always consult a qualified healthcare professional before making any changes to your diet, exercise, or health regimen. Use this app at your own risk. If you'd like an Accredited Practicing Dietitian (APD), please visit the Monash Nutrition/Dietetics Clinic:",
            fontSize  = 14.sp,
            textAlign = TextAlign.Center,
            color     = Color.Gray,
            modifier  = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text      = "https://www.monash.edu/medicine/scs/nutrition/clinics/nutrition",
            fontSize  = 14.sp,
            color     = Color.Blue,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onContinue,
            colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE)),
            shape   = RoundedCornerShape(8.dp),
            modifier= Modifier.fillMaxWidth(0.8f)
        ) {
            Text(text = "Get Started", fontSize = 18.sp, color = Color.White)
        }
        Spacer(Modifier.height(32.dp))

        Text(
            text     = "Designed with ❤ by Sebastian Hartono (32933010)",
            fontSize = 12.sp,
            color    = Color.Gray
        )
    }
}