package com.example.oopassignment.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.oopassignment.data.OOPDataSource
import com.example.oopassignment.data.OOPPrinciple
import com.example.oopassignment.ui.theme.OOPASSIGNMENTTheme

@Composable
fun PrincipleListContent(
    principles: List<OOPPrinciple>,
    onPrincipleClick: (OOPPrinciple) -> Unit,
    modifier: Modifier = Modifier,
    selectedPrincipleId: String? = null
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp)
    ) {
        items(principles) { principle ->
            PrincipleItem(
                principle = principle,
                onClick = { onPrincipleClick(principle) },
                isSelected = principle.id == selectedPrincipleId
            )
        }
    }
}

@Composable
fun PrincipleItem(
    principle: OOPPrinciple,
    onClick: () -> Unit,
    isSelected: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = principle.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = principle.shortDescription,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun PrincipleListPreview() {
    OOPASSIGNMENTTheme {
        PrincipleListContent(
            principles = OOPDataSource.principles,
            onPrincipleClick = {}
        )
    }
}
