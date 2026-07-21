package com.example.oopassignment.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.Scaffold
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey as BaseNavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.oopassignment.data.OOPDataSource
import com.example.oopassignment.navigation.Home
import com.example.oopassignment.navigation.PrincipleDetail

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdaptiveApp(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Home as BaseNavKey)
    val listDetailStrategy = rememberListDetailSceneStrategy<BaseNavKey>()
    val principles = OOPDataSource.principles

    val myEntryProvider = entryProvider<BaseNavKey> {
        addEntryProvider(
            key = Home as BaseNavKey,
            metadata = ListDetailSceneStrategy.listPane(
                detailPlaceholder = {
                    PrincipleDetailContent(principle = null)
                }
            )
        ) {
            PrincipleListContent(
                principles = principles,
                onPrincipleClick = { principle ->
                    backStack.add(PrincipleDetail(principle.id))
                }
            )
        }

        addEntryProvider(
            clazz = PrincipleDetail::class,
            metadata = { detailKey ->
                ListDetailSceneStrategy.detailPane()
            }
        ) { detailKey ->
            val selectedPrinciple = principles.find { it.id == detailKey.principleId }
            PrincipleDetailContent(
                principle = selectedPrinciple
            )
        }
    }

    val entries = rememberDecoratedNavEntries(
        backStack = backStack,
        entryProvider = myEntryProvider
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.systemBars
    ) { innerPadding ->
        NavDisplay(
            entries = entries,
            onBack = { 
                if (backStack.size > 1) {
                    backStack.removeAt(backStack.size - 1)
                }
            },
            sceneStrategies = listOf(listDetailStrategy),
            modifier = Modifier.padding(innerPadding).then(modifier)
        )
    }
}
