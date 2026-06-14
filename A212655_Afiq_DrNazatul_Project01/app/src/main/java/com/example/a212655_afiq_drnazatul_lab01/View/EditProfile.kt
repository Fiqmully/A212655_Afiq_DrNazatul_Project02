package com.example.a212655_afiq_drnazatul_lab01

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun EditProfileLayout(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = viewModel()
) {
    val userProfile by viewModel.userProfile.collectAsState()
    
    // Draft states for editing
    var nameDraft by remember(userProfile) { mutableStateOf(userProfile.name) }
    var emailDraft by remember(userProfile) { mutableStateOf(userProfile.email) }

    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = Icons.Filled.AccountCircle,
            contentDescription = "Profile Picture",
            modifier = Modifier
                .padding(top = 16.dp, start = 10.dp, end = 10.dp)
                .size(100.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        NameTextField(name = nameDraft, onValueChange = { nameDraft = it })
        EmailTextField(email = emailDraft, onValueChange = { emailDraft = it })
        
        Button(
            onClick = { viewModel.updateProfile(nameDraft, emailDraft) },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Update Profile")
        }
    }
}

@Composable
fun NameTextField(
    name: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
) {
    OutlinedTextField(
        value = name,
        onValueChange = onValueChange,
        label = { Text("Name") },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Name Icon",
                modifier = Modifier.size(30.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        },
        modifier = modifier
    )
}

@Composable
fun EmailTextField(
    email: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
) {
    OutlinedTextField(
        value = email,
        onValueChange = onValueChange,
        label = { Text("Email") },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.MailOutline,
                contentDescription = "Email Icon",
                modifier = Modifier.size(30.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun EditProfileLayoutPreview() {
    EditProfileLayout()
}
