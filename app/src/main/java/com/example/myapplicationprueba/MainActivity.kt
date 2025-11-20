package com.example.myapplicationprueba

import android.app.Application
import android.content.res.Configuration
import android.os.Bundle
import android.os.Message
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplicationprueba.ui.theme.MyApplicationPruebaTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            setContent{
                MyApplicationPruebaTheme {
                    Surface {
                        Conversation(SampleData.conversationSample)
                    }
                }
            }
        }
    }

    data class Message(val author: String, val body:String)


    @Composable
    fun MessageCard(msg: Message){
        Row(modifier = Modifier.padding(all= 30.dp)){
         Image(
            painter = painterResource(R.drawable.images),
            contentDescription = "Contac profile picture",
             modifier = Modifier.
             size(50.dp)
                 .clip(CircleShape)
                 .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )
            Spacer(modifier = Modifier.width(20.dp))
        //Realizamos un si el mensaje se expande o no en esta variable
            var isExpanded by remember { mutableStateOf(false) }
        //surColor se actualizara gradualmente de un color a otro
            val surfaceColor by animateColorAsState(
                if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
            )

        Column(Modifier.clickable{isExpanded=!isExpanded}) {
            Text(text = msg.author,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(20.dp))
            Surface (shape = MaterialTheme.shapes.medium, shadowElevation=1.dp,
                //El color de la superfice cambiara gradualmente del color primary
                color = surfaceColor,
                //animateContentSize cambiara el tamaño de la superfice gradualmente
                modifier = Modifier.animateContentSize().padding(1.dp),
                ){
                Text(text = msg.body, modifier = Modifier.padding(4.dp),
                    maxLines = if(isExpanded) Int.MAX_VALUE else 1,
                    style = MaterialTheme.typography.bodyMedium)
            }
         }
        }
    }

    
    @Composable
    fun Conversation(messages: List<Message>){
        LazyColumn{
            items(messages) {
                message ->
                MessageCard(message)
            }
        }
    }

    @Preview
    @Composable
    fun PreviewConversation(){
        MyApplicationPruebaTheme {
            Conversation(SampleData.conversationSample)
        }
    }

    @Preview(name="light Modon")
    @Preview(
       uiMode= Configuration.UI_MODE_NIGHT_YES,
        showBackground= true,
        name="Dark Mode"
    )
    @Composable
    fun PreviewMessageCard(){
        MyApplicationPruebaTheme {
            Surface {
                MessageCard(
                    msg= Message(author="Lexi", body="Hey, take a look at Jettpack compose, it's great")
                )
            }
        }

    }
}
