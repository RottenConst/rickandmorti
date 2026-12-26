package org.example.rickandmorti.presentation.screens.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import compose.icons.TablerIcons
import compose.icons.tablericons.Search

@Composable
fun SearchPortalBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        leadingIcon = {
            Icon(
                imageVector = TablerIcons.Search,
                null
            )
        },
        placeholder = {
            Text(text = "Search dimension...", color = Color.White)
        },
        shape = RoundedCornerShape(24.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color(0xFF182028),
            unfocusedContainerColor = Color(0xFF182028)
        )
    )
}

@Preview(name = "Search Portal Bar")
@Composable
private fun SearchPortalBarPreview() {
    Box(
        modifier = Modifier
            .wrapContentSize()
            .background(Color(0xFF0D0D1A))
            .padding(16.dp)
    ) {
        SearchPortalBar(
            query = "",
            onQueryChange = {}
        )
    }
}