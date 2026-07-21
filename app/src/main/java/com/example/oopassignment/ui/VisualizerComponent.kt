package com.example.oopassignment.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material.icons.rounded.Dialpad
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.oopassignment.logic.Phone
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun VisualizerComponent(
    principleId: String,
    modifier: Modifier = Modifier
) {
    val phones = remember {
        listOf(
            Phone.SmartPhone("Pixel 8"),
            Phone.BasicPhone("Nokia 3310")
        )
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceColorAtElevation(2.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "OOP Visualizer: ${principleId.replaceFirstChar { it.uppercase() }}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        when (principleId) {
            "polymorphism" -> PolymorphismVisualizer(phones)
            "inheritance" -> InheritanceVisualizer(phones)
            "encapsulation" -> EncapsulationVisualizer()
            "abstraction" -> AbstractionVisualizer()
            else -> Text("Visualizer for this principle is coming soon!")
        }
    }
}

@Composable
fun PolymorphismVisualizer(phones: List<Phone>) {
    var selectedPhone by remember { mutableStateOf<Phone?>(null) }
    var actionResult by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Same action, different behavior. Each phone implements 'performCoreFunction()' in its own way.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            phones.forEach { phone ->
                PhoneAvatar(
                    phone = phone,
                    isSelected = selectedPhone == phone,
                    onClick = {
                        selectedPhone = phone
                        actionResult = ""
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                selectedPhone?.let {
                    scope.launch {
                        actionResult = it.performCoreFunction()
                        delay(2000)
                        actionResult = ""
                    }
                }
            },
            enabled = selectedPhone != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Trigger .performCoreFunction()")
        }

        AnimatedVisibility(
            visible = actionResult.isNotEmpty(),
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut()
        ) {
            Text(
                text = actionResult,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.tertiary
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Composable
fun InheritanceVisualizer(phones: List<Phone>) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Hierarchy: Subclasses (SmartPhone, BasicPhone) inherit basic traits from the 'Phone' base class.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Box(
            modifier = Modifier
                .padding(8.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(12.dp)
        ) {
            Text(
                "Base Class: Phone",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Icon(
            imageVector = Icons.Rounded.PlayArrow,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.outline
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            phones.forEach { phone ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.secondaryContainer)
                            .padding(8.dp)
                    ) {
                        Text(
                            phone::class.simpleName ?: "Phone",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    Text(
                        text = "is-a Phone",
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

@Composable
fun EncapsulationVisualizer() {
    var batteryLevel by remember { mutableStateOf(50) }
    var message by remember { mutableStateOf("Initial battery: 50%") }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Data Protection: You can't set 'batteryLevel' directly to 200%. You must use 'charge()' which validates the input.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Private batteryLevel", style = MaterialTheme.typography.labelSmall)
                Text(
                    "$batteryLevel%",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                batteryLevel = (batteryLevel + 10).coerceAtMost(100)
                message = "Success: Charged +10% via .charge()"
            }) {
                Text("Charge 10%")
            }
            OutlinedButton(onClick = {
                message = "Error: Access Denied. Cannot modify field directly."
            }) {
                Text("Hack Battery")
            }
        }

        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = if (message.startsWith("Error")) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 16.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun AbstractionVisualizer() {
    var isOperating by remember { mutableStateOf(false) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Interface vs Implementation: You press the icon to launch an app, hiding the millions of lines of code executing in the background.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(if (isOperating) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isOperating) Icons.Rounded.Smartphone else Icons.Rounded.PlayArrow,
                contentDescription = null,
                tint = if (isOperating) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { isOperating = !isOperating }) {
            Text(if (isOperating) "Close App" else "Open App")
        }
        
        if (isOperating) {
            Text(
                "App is running... Complexity hidden.",
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun PhoneAvatar(
    phone: Phone,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(if (isSelected) 1.2f else 1f)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp)
    ) {
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .size(64.dp)
                .padding(if (isSelected) 0.dp else 4.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = phone.icon,
                    contentDescription = phone.brand,
                    modifier = Modifier.size(32.dp),
                    tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Text(
            text = phone.brand,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
