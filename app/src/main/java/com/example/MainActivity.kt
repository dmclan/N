package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          TicTacToeScreen(modifier = Modifier.padding(innerPadding))
        }
      }
    }
  }
}

@Composable
fun TicTacToeScreen(modifier: Modifier = Modifier) {
  var board by remember { mutableStateOf(List(9) { "" }) }
  var isXTurn by remember { mutableStateOf(true) }
  var winner by remember { mutableStateOf<String?>(null) }
  var isDraw by remember { mutableStateOf(false) }
  var xWins by remember { mutableIntStateOf(0) }
  var oWins by remember { mutableIntStateOf(0) }

  fun checkGameState() {
    val lines = listOf(
      listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // Rows
      listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // Cols
      listOf(0, 4, 8), listOf(2, 4, 6)                   // Diagonals
    )
    for (line in lines) {
      val (a, b, c) = line
      if (board[a].isNotEmpty() && board[a] == board[b] && board[a] == board[c]) {
        winner = board[a]
        if (winner == "X") xWins++ else oWins++
        return
      }
    }
    if (board.all { it.isNotEmpty() } && winner == null) {
      isDraw = true
    }
  }

  val bgColor = Color(0xFFFDFBFF)
  val textColor = Color(0xFF1A1C1E)
  val iconColor = Color(0xFF44474E)
  val playerXActiveBg = Color(0xFFD1E4FF)
  val playerXActiveText = Color(0xFF001D36)
  val primaryColor = Color(0xFF0061A4)
  val playerOInactiveBg = Color(0xFFE1E2EC)
  val playerOInactiveText = Color(0xFF44474E)
  val cellBg = Color(0xFFF3F3FA)
  val colorO = Color(0xFF984061)

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(bgColor)
  ) {
    // App Bar
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(64.dp)
        .padding(horizontal = 16.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Icon(Icons.Default.Close, contentDescription = "Close", tint = iconColor)
        Text("Tic Tac Toe", fontSize = 20.sp, fontWeight = FontWeight.Medium, color = textColor)
      }
      Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(Icons.Default.Refresh, contentDescription = "History", tint = iconColor, modifier = Modifier.padding(8.dp))
        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = iconColor, modifier = Modifier.padding(8.dp))
      }
    }

    // Scoreboard
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp, vertical = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      val isXActive = isXTurn && winner == null && !isDraw
      Box(
        modifier = Modifier
          .weight(1f)
          .clip(RoundedCornerShape(24.dp))
          .background(if (isXActive) playerXActiveBg else playerOInactiveBg)
          .border(
            width = 2.dp,
            color = if (isXActive) primaryColor else Color.Transparent,
            shape = RoundedCornerShape(24.dp)
          )
          .padding(16.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text("PLAYER X", fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = if (isXActive) playerXActiveText else playerOInactiveText)
          Spacer(modifier = Modifier.height(4.dp))
          Text(xWins.toString().padStart(2, '0'), fontSize = 30.sp, fontWeight = FontWeight.SemiBold, color = if (isXActive) playerXActiveText else playerOInactiveText)
          Spacer(modifier = Modifier.height(8.dp))
          Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(if (isXActive) primaryColor else Color.Transparent))
        }
      }

      val isOActive = !isXTurn && winner == null && !isDraw
      Box(
        modifier = Modifier
          .weight(1f)
          .clip(RoundedCornerShape(24.dp))
          .background(if (isOActive) playerXActiveBg else playerOInactiveBg)
          .border(
            width = 2.dp,
            color = if (isOActive) primaryColor else Color.Transparent,
            shape = RoundedCornerShape(24.dp)
          )
          .padding(16.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text("PLAYER O", fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = if (isOActive) playerXActiveText else playerOInactiveText)
          Spacer(modifier = Modifier.height(4.dp))
          Text(oWins.toString().padStart(2, '0'), fontSize = 30.sp, fontWeight = FontWeight.SemiBold, color = if (isOActive) playerXActiveText else playerOInactiveText)
          Spacer(modifier = Modifier.height(8.dp))
          Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(if (isOActive) primaryColor else Color.Transparent))
        }
      }
    }

    // Game Status Area
    val statusText = when {
      winner != null -> "Player $winner wins!"
      isDraw -> "It's a draw!"
      else -> "Your turn, Player ${if (isXTurn) "X" else "O"}"
    }
    Text(
      text = statusText,
      color = primaryColor,
      fontWeight = FontWeight.Medium,
      fontSize = 18.sp,
      modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
      textAlign = TextAlign.Center
    )

    // Game Grid
    Box(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
        .padding(horizontal = 24.dp),
      contentAlignment = Alignment.Center
    ) {
      Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth(0.9f).aspectRatio(1f)
      ) {
        for (i in 0 until 3) {
          Row(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            for (j in 0 until 3) {
              val index = i * 3 + j
              val cellValue = board[index]
              Box(
                modifier = Modifier
                  .weight(1f)
                  .fillMaxHeight()
                  .clip(RoundedCornerShape(16.dp))
                  .background(cellBg)
                  .clickable(enabled = cellValue.isEmpty() && winner == null) {
                    val newBoard = board.toMutableList()
                    newBoard[index] = if (isXTurn) "X" else "O"
                    board = newBoard
                    isXTurn = !isXTurn
                    checkGameState()
                  }
                  .testTag("cell_$index"),
                contentAlignment = Alignment.Center
              ) {
                if (cellValue.isNotEmpty()) {
                  Text(
                    text = if (cellValue == "X") "×" else "○",
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Light,
                    color = if (cellValue == "X") primaryColor else colorO,
                    modifier = Modifier.offset(y = (-4).dp)
                  )
                }
              }
            }
          }
        }
      }
    }

    // Bottom Actions
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(start = 24.dp, end = 24.dp, bottom = 32.dp, top = 16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Button(
        onClick = { 
          board = List(9) { "" }
          isXTurn = true
          winner = null
          isDraw = false
        },
        modifier = Modifier
          .fillMaxWidth()
          .height(56.dp)
          .testTag("restart_button"),
        colors = ButtonDefaults.buttonColors(containerColor = primaryColor, contentColor = Color.White),
        shape = RoundedCornerShape(28.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
      ) {
        Text("Reset Game", fontSize = 16.sp, fontWeight = FontWeight.Medium)
      }
      
      // Bottom Nav
      Row(
        modifier = Modifier.fillMaxWidth().height(48.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = primaryColor)
          Text("PLAY", fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = primaryColor)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(0.5f)) {
          Icon(Icons.Default.Star, contentDescription = "Ranks", tint = iconColor)
          Text("RANKS", fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = iconColor)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(0.5f)) {
          Icon(Icons.Default.Person, contentDescription = "Social", tint = iconColor)
          Text("SOCIAL", fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, color = iconColor)
        }
      }
    }
  }
}
