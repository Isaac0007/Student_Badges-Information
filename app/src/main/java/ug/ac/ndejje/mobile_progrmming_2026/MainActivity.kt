package ug.ac.ndejje.mobile_progrmming_2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ug.ac.ndejje.mobile_progrmming_2026.ui.theme.Mobile_progrmming_2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mobile_progrmming_2026Theme {
                StudentDirectory(provider = StudentProvider())

            }
        }
    }
}

@Composable
fun StudentInfo(student: Student) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Image(
            painter = painterResource(id = student.profileImageId),
            contentDescription = "Profile Image",
            modifier = Modifier
                .size(115.dp)
                .clip(RoundedCornerShape(percent = 20))
                .padding(bottom = 8.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = student.name,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = student.regNumber,
            color = Color.Gray
        )
        Text(
            text = student.programme,
            color = Color.Gray
        )
    }

}

@Composable
fun StudentIDcard(student: Student,provider: StudentProvider){
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        )

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            StudentInfo(student)
            Button(onClick = {StudentProvider.toggleverification(student.id)},
                colors = ButtonDefaults.buttonColors(
                    containerColor = if(student.isVerified)
                    Color.Green else Color.Red

                )
            ){
                Text(
                    text=if (student.isVerified) "Present" else "Absent"
                ) }
        }

    }
}
@Composable
fun StudentDirectory(provider: StudentProvider){
    var searchQuery by remember { mutableStateOf("") }
    val filteredStudents= StudentProvider.studentList.filter{
        student->student.name.contains(searchQuery,
            ignoreCase=true)
         }
        .sortedBy { it.name
    }

    val students= StudentProvider.studentList
    Column {
        TextField(
            value = searchQuery,
            onValueChange = { newValue -> searchQuery = newValue },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = TextFieldDefaults.colors(focusedIndicatorColor=Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent ),
            label = { Text(text = "Search Students") },
            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null
                )
            }
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp)
        ) {

            items(filteredStudents) { student ->
                StudentIDcard(student = student, provider= provider)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun StudentInfoPreview() {
    Mobile_progrmming_2026Theme {
        StudentDirectory(provider = StudentProvider())
    }
}
