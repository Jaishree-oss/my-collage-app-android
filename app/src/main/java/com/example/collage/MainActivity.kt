
package com.example.collage
/////NOTE:
/////ALL NORMAL MODES ARE INCLUDED AND SOME HACKER MODES LIKE PHOTO PICKER IS ALSO INCLUDED

import android.R.attr.fontWeight
import android.R.attr.text
import android.app.Instrumentation
import android.inputmethodservice.Keyboard
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.indication
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.collage.ui.theme.COLLAGETheme
import org.jetbrains.annotations.Async
import java.net.CookieStore
import coil.compose.AsyncImage


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //screen state
            var currentScreen by remember { mutableStateOf(1) }
            val scrollState = rememberScrollState()
            var selectedLayout by remember { mutableStateOf(0) }
            //image states
            var slot1Image by remember { mutableStateOf<Uri?>(null) }
            var slot2Image by remember { mutableStateOf<Uri?>(null) }
            var slot3Image by remember { mutableStateOf<Uri?>(null) }
            var slot4Image by remember { mutableStateOf<Uri?>(null) }
            var slot5Image by remember { mutableStateOf<Uri?>(null) }
            var targetSlot by remember { mutableStateOf<Int?>(null) }
            //slider states
            var boxSpacing by remember { mutableStateOf(4f) }
            var cornerRadius by remember { mutableStateOf(16f) }
            //photo picker launcher
            val photoPickerLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.PickVisualMedia(), onResult = { uri ->
                    if (uri != null) {
                        when (targetSlot) {
                            1 -> slot1Image = uri
                            2 -> slot2Image = uri
                            3 -> slot3Image = uri
                            4 -> slot4Image = uri
                            5 -> slot5Image = uri
                        }
                    }
                })




            if (currentScreen == 1) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black)
                        .padding(20.dp)
                        .verticalScroll(scrollState)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(20.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White)


                    ) {
                        Text(
                            text = "GALLERY",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily=FontFamily.Serif,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(0.9f)

                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "CHOOSE LAYOUT",
                        fontSize = 24.sp,
                        fontFamily=FontFamily.Serif,
                        fontWeight = FontWeight.Bold,

                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.LightGray)

                            ) {
                                Text(
                                    text = "2 GRID",
                                    fontSize = 18.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily=FontFamily.Serif,
                                    modifier = Modifier
                                        .padding(6.dp)
                                )
                            }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .clickable {
                                        selectedLayout = 2
                                        currentScreen = 2
                                        slot1Image = null
                                        slot2Image = null
                                        slot3Image = null
                                        slot4Image = null
                                        slot5Image = null

                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(Color.LightGray),
                                elevation = CardDefaults.cardElevation(8.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.grid2
                                    ),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxSize()
                                )
                            }
                            Spacer(modifier = Modifier.height(20.dp))////////
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.LightGray)

                            ) {
                                Text(
                                    text = "4 GRID",
                                    fontSize = 18.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily=FontFamily.Serif,
                                    modifier = Modifier.padding(6.dp)
                                )
                            }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .clickable {
                                        selectedLayout = 4
                                        currentScreen = 2
                                        slot1Image = null
                                        slot2Image = null
                                        slot3Image = null
                                        slot4Image = null
                                        slot5Image = null
                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(Color.LightGray),
                                elevation = CardDefaults.cardElevation(8.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.grid4
                                    ),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxSize()
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.LightGray)

                            ) {
                                Text(
                                    text = "3 GRID",
                                    fontSize = 18.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily=FontFamily.Serif,
                                    modifier = Modifier.padding(6.dp)
                                )
                            }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .clickable {
                                        selectedLayout = 3
                                        currentScreen = 2
                                        slot1Image = null
                                        slot2Image = null
                                        slot3Image = null
                                        slot4Image = null
                                        slot5Image = null
                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(Color.LightGray),
                                elevation = CardDefaults.cardElevation(8.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.grid3
                                    ),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxSize()
                                )
                            }
                            Spacer(modifier=Modifier.height(18.dp))
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.LightGray)

                            ) {
                                Text(
                                    text = "5 GRID",
                                    fontSize = 18.sp,
                                    color = Color.Black,
                                    fontFamily=FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(6.dp)
                                )
                            }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .clickable {
                                        selectedLayout = 5
                                        currentScreen = 2
                                        slot1Image = null
                                        slot2Image = null
                                        slot3Image = null
                                        slot4Image = null
                                        slot5Image = null
                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(Color.LightGray),
                                elevation = CardDefaults.cardElevation(8.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = R.drawable.grid5
                                    ),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxSize()
                                )
                            }
                        }
                    }

                }
            } else {
                //2nd screen
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text(
                                text = "Back",
                                color = Color.Green,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .padding(20.dp)
                                    .clickable {
                                        currentScreen = 1
                                    })
                            Spacer(modifier = Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .padding(20.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.White)


                            ) {
                                Text(
                                    text = "GALLERY",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily=FontFamily.Serif,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth(0.9f)

                                )
                            }

                            Text(
                                    text = "CUSTOM EDITOR",
                                    color = Color.White,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(6.dp)
                                )
                            //iiiiiiiii
                            Spacer(modifier=Modifier.height(16.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.8f)
                                    .height(380.dp)

                            ) {
                                when (selectedLayout) {
                                    2 -> {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(350.dp)
                                                .clip(RoundedCornerShape(cornerRadius.dp))
                                                .background(Color.DarkGray),
                                            horizontalArrangement = Arrangement.Center

                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .fillMaxHeight()
                                                    .background(
                                                        if (slot1Image == null) Color.LightGray
                                                        else Color.Transparent
                                                    )
                                                    .clickable {
                                                        targetSlot = 1
                                                        photoPickerLauncher.launch(
                                                            PickVisualMediaRequest(
                                                                ActivityResultContracts.PickVisualMedia.ImageOnly
                                                            )
                                                        )
                                                    }////////////

                                            ) {
                                                slot1Image?.let { uri ->
                                                    ZoomAsyncImage(
                                                        model = uri,
                                                        modifier = Modifier.fillMaxSize()


                                                    )
                                                }

                                            }
                                            Spacer(modifier = Modifier.width(boxSpacing.dp))

                                            Box(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .fillMaxHeight()
                                                    .background(
                                                        if (slot2Image == null) Color.LightGray else Color.Transparent
                                                    )
                                                    .clickable {
                                                        targetSlot = 2
                                                        photoPickerLauncher.launch(
                                                            PickVisualMediaRequest(
                                                                ActivityResultContracts.PickVisualMedia.ImageOnly
                                                            )
                                                        )
                                                    }) {
                                                slot2Image?.let { uri ->
                                                    ZoomAsyncImage(
                                                        model = uri,
                                                        modifier = Modifier.fillMaxSize()


                                                    )
                                                }
                                            }


                                        }


                                    }

                                    3 -> {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(350.dp)
                                                .clip(RoundedCornerShape(cornerRadius.dp))
                                                .background(Color.DarkGray),
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Column(//left column
                                                modifier = Modifier
                                                    .fillMaxHeight()
                                                    .weight(1f)

                                            ) {
                                                Box(//top left
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot1Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 1
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot1Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(boxSpacing.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot1Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 2
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot2Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                            }
                                            Spacer(modifier = Modifier.width(boxSpacing.dp))
                                            Box(
                                                modifier = Modifier
                                                    .weight(1f)

                                                    .fillMaxHeight()
                                                    .background(
                                                        if (slot3Image == null) Color.LightGray
                                                        else Color.Transparent
                                                    )
                                                    .clickable {
                                                        targetSlot = 3
                                                        photoPickerLauncher.launch(
                                                            PickVisualMediaRequest(
                                                                ActivityResultContracts.PickVisualMedia.ImageOnly
                                                            )
                                                        )
                                                    }) {
                                                slot3Image?.let { uri ->
                                                    ZoomAsyncImage(
                                                        model = uri,
                                                        modifier = Modifier.fillMaxSize()


                                                    )
                                                }
                                            }

                                        }


                                    }//
                                    4 -> {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(350.dp)
                                                .clip(RoundedCornerShape(cornerRadius.dp))
                                                .background(Color.DarkGray),
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxHeight()
                                                    .weight(1f)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot1Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )

                                                        .clickable {
                                                            targetSlot = 1
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot1Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(boxSpacing.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot2Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 2
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot2Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                            }//
                                            Spacer(modifier = Modifier.width(boxSpacing.dp))
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxHeight()
                                                    .weight(1f)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot3Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 3
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot3Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(boxSpacing.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot2Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 4
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot4Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                            }
                                        }//////////
                                    }


                                    5-> {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(350.dp)
                                                .clip(RoundedCornerShape(cornerRadius.dp))
                                                .background(Color.DarkGray),
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxHeight()
                                                    .weight(1f)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot1Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )

                                                        .clickable {
                                                            targetSlot = 1
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot1Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(boxSpacing.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot2Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 2
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot2Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(boxSpacing.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot3Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )

                                                        .clickable {
                                                            targetSlot = 3
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot3Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                            }//
                                            Spacer(modifier=Modifier.width(boxSpacing.dp))
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxHeight()
                                                    .weight(1f)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot4Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )

                                                        .clickable {
                                                            targetSlot = 4
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot4Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(boxSpacing.dp))
                                                Box(
                                                    modifier = Modifier
                                                        .weight(1f)

                                                        .fillMaxWidth()
                                                        .background(
                                                            if (slot5Image == null) Color.LightGray
                                                            else Color.Transparent
                                                        )
                                                        .clickable {
                                                            targetSlot = 5
                                                            photoPickerLauncher.launch(
                                                                PickVisualMediaRequest(
                                                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                                                )
                                                            )
                                                        }) {
                                                    slot5Image?.let { uri ->
                                                        ZoomAsyncImage(
                                                            model = uri,
                                                            modifier = Modifier.fillMaxSize()


                                                        )
                                                    }
                                                }

                                            }////////
                                        }
                                    }
                                }

                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            Column(
                                modifier= Modifier.fillMaxWidth(),
                                verticalArrangement=Arrangement.spacedBy(12.dp)
                            ) {
                                Column {
                                    Box(
                                        modifier= Modifier
                                            .clip(RoundedCornerShape(5.dp))
                                            .background(Color.LightGray)
                                    ){Text(
                                        text="CornerRadius:${cornerRadius.toInt()}",
                                        color=Color.Black,
                                        fontSize=18.sp,
                                        fontWeight=FontWeight.Bold,
                                        modifier=Modifier.padding(6.dp)
                                    )

                                    }
                                    Slider(
                                        value=cornerRadius,
                                        onValueChange = {cornerRadius=it},
                                        valueRange=0f..25f
                                    )
                                    Box(
                                        modifier= Modifier
                                            .clip(RoundedCornerShape(5.dp))
                                            .background(Color.LightGray)
                                    ){Text(
                                        text="Spacing:${boxSpacing.toInt()}",
                                        color=Color.Black,
                                        fontSize=18.sp,
                                        fontWeight=FontWeight.Bold,
                                        modifier=Modifier.padding(6.dp)
                                    )

                                    }
                                    Slider(
                                        value=cornerRadius,
                                        onValueChange = {cornerRadius=it},
                                        valueRange=0f..20f
                                    )
                                }

                            }
                            Box(
                                modifier=Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .padding(5.dp)
                                    .background(Color.LightGray)
                                    .fillMaxWidth()
                            ){
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ){
                                    Box(

                                        modifier= Modifier
                                            .padding(6.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Color.Black)
                                            .clickable{}
                                            .weight(1f),
                                        contentAlignment=Alignment.Center

                                    ){
                                        Text(
                                            text="SAVE",
                                            fontSize=18.sp,
                                            fontWeight=FontWeight.Bold,
                                            color=Color.White,
                                            textAlign= TextAlign.Center,
                                            modifier=Modifier.padding(10.dp)

                                        )

                                    }
                                    Box(
                                        modifier= Modifier
                                            .padding(6.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Color.Black)
                                            .clickable{}
                                            .weight(1f),
                                        contentAlignment=Alignment.Center
                                    ){
                                        Text(
                                            text="EXPORT",
                                            fontSize=18.sp,
                                            fontWeight=FontWeight.Bold,
                                            color=Color.White,
                                            textAlign= TextAlign.Center,
                                            modifier=Modifier.padding(10.dp)
                                        )

                                    }
                                }
                            }
                        }


                    }

                }


            }
        }
    }
}

@Composable
fun ZoomAsyncImage(
    model:Uri,
    modifier:Modifier= Modifier
){
    var scale by remember{mutableStateOf(1f)}
    var offset by remember{mutableStateOf(Offset.Zero)}

    var rotation by remember{mutableStateOf(0f)}

    Box(
        modifier= Modifier
            .clipToBounds()
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, rotate ->
                    scale = (scale * zoom).coerceIn(1f, 6.5f)
                    rotation += rotate
                    offset += pan


                }
            }
    ){
        AsyncImage(
            model=model,
            contentDescription = null,
            contentScale = ContentScale.Crop    ,
            modifier= Modifier
                .fillMaxSize()
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    rotationZ = rotation,
                    translationX = offset.x,
                    translationY = offset.y
                )
        )
    }
}