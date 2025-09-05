package pe.edu.upc.appprimerproyectojpc

import android.media.Image
import android.os.Bundle
import android.security.identity.PersonalizationData
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PersonalData("Romina")
        }
    }
}

@Composable
private fun PersonalData(name: String, modifier: Modifier= Modifier){
    MaterialTheme {
        Column(modifier = modifier.fillMaxSize().padding(top = 40.dp)) {
            Text("My name is $name", style = MaterialTheme.typography.displayMedium)
            Text("Email: empanada@upc.edu.pe")
            Text("NRC 1824")
            Text("Ciclo-202520")
            Image(painter = painterResource(id = R.drawable.cat),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp)
                    .clip(shape = RoundedCornerShape(20.dp)
                    ))
        }
            }
        }


@Composable
@Preview
fun PreviewPersonalData(){
    PersonalData("Empanada")
}
