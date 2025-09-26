package com.example.comfama.presentation.ui.component

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.comfama.R
import com.example.comfama.presentation.ui.theme.ComfamaTheme

@Composable
fun IndicatorCartIconButton(amount: Int, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = LocalIndication.current,
                onClick = { onClick() },
            )
            .padding(16.dp)
    ) {
        BadgedBox(
            badge = {
                when {
                    amount >= 10 -> Badge {
                        Text(stringResource(R.string.overflow_amount_cart_items))
                    }

                    amount > 0 -> Badge {
                        Text(amount.toString())
                    }
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = stringResource(R.string.shopping_cart),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    ComfamaTheme {
        Column {
            IndicatorCartIconButton(0) {}
            IndicatorCartIconButton(3) {}
            IndicatorCartIconButton(12) {}
        }
    }
}
