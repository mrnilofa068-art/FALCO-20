package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.RegistrationEntity
import com.example.data.local.TournamentEntity
import com.example.data.local.TournamentStatus
import com.example.data.local.UserEntity
import com.example.ui.theme.CrimsonAlert
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.CyberGold
import com.example.ui.theme.CyberGoldContainer
import com.example.ui.theme.CyanTactical
import com.example.ui.theme.EmberOrange
import com.example.ui.theme.EmberOrangeBright
import com.example.ui.theme.EmberOrangeContainer
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonEmeraldContainer
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SlateOutline
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceElevated
import com.example.ui.theme.SlateSurfaceHighlight
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

data class ArenaModeCategory(
    val key: String,
    val title: String,
    val matchKeys: List<String>,
    @DrawableRes val imageRes: Int,
    val accentColor: Color
)

object ArenaModeCatalog {
    const val ALL_KEY = "ALL"

    val modes: List<ArenaModeCategory> = listOf(
        ArenaModeCategory(
            key = "solo_br",
            title = "SOLO BR MATCH",
            matchKeys = listOf("BR Solo", "Solo BR Match", "Solo"),
            imageRes = R.drawable.img_mode_solo_br_1797070990932,
            accentColor = CyanTactical
        ),
        ArenaModeCategory(
            key = "duo_br",
            title = "DUO BR MATCH",
            matchKeys = listOf("BR Duo", "Duo BR Match", "Duo"),
            imageRes = R.drawable.img_hero_arena_1796888545911,
            accentColor = EmberOrangeBright
        ),
        ArenaModeCategory(
            key = "pro_league",
            title = "PRO LEAGUE",
            matchKeys = listOf("Pro League", "BR Squad", "Squad"),
            imageRes = R.drawable.img_mode_pro_league_1797070992896,
            accentColor = CyberGold
        ),
        ArenaModeCategory(
            key = "survival",
            title = "SURVIVAL",
            matchKeys = listOf("Survival"),
            imageRes = R.drawable.img_mode_survival_1797070993035,
            accentColor = NeonEmerald
        ),
        ArenaModeCategory(
            key = "cs_4v4",
            title = "CS 4 VS 4",
            matchKeys = listOf("CS 4v4", "CS 4 VS 4"),
            imageRes = R.drawable.img_mode_clash_squad_1797070994459,
            accentColor = CyanTactical
        ),
        ArenaModeCategory(
            key = "clash_squad",
            title = "CLASH SQUAD",
            matchKeys = listOf("Clash Squad"),
            imageRes = R.drawable.img_tactical_map_1796888545729,
            accentColor = EmberOrange
        ),
        ArenaModeCategory(
            key = "lone_wolf",
            title = "LONE WOLF",
            matchKeys = listOf("Lone Wolf"),
            imageRes = R.drawable.img_mode_one_tap_1797070993229,
            accentColor = CrimsonAlert
        ),
        ArenaModeCategory(
            key = "one_tap",
            title = "ONE TAP ONLY",
            matchKeys = listOf("One Tap Only", "One Tap"),
            imageRes = R.drawable.img_mode_pro_league_1797070992896,
            accentColor = CyberGold
        )
    )

    fun matchesCategory(tournament: TournamentEntity, modeKey: String): Boolean {
        if (modeKey == ALL_KEY) return true
        val category = modes.firstOrNull { it.key == modeKey } ?: return true
        val raw = tournament.mode.trim()
        return category.matchKeys.any { key -> raw.equals(key, ignoreCase = true) }
    }

    fun categoryTitle(modeKey: String): String {
        if (modeKey == ALL_KEY) return "ALL MATCHES"
        return modes.firstOrNull { it.key == modeKey }?.title ?: "FREE FIRE MATCHES"
    }

    @DrawableRes
    fun imageForTournament(tournament: TournamentEntity): Int {
        val raw = tournament.mode.trim()
        return modes.firstOrNull { cat ->
            cat.matchKeys.any { it.equals(raw, ignoreCase = true) }
        }?.imageRes ?: R.drawable.img_mode_pro_league_1797070992896
    }

    fun displayTypeLabel(mode: String): String = when {
        mode.contains("4v4", ignoreCase = true) || mode.contains("4 VS 4", ignoreCase = true) -> "4v4"
        mode.contains("Clash Squad", ignoreCase = true) -> "Clash Squad"
        mode.contains("Squad", ignoreCase = true) || mode.contains("Pro League", ignoreCase = true) -> "Squad"
        mode.contains("Duo", ignoreCase = true) -> "Duo"
        mode.contains("Lone Wolf", ignoreCase = true) -> "1v1"
        mode.contains("One Tap", ignoreCase = true) -> "One Tap"
        mode.contains("Survival", ignoreCase = true) -> "Survival"
        else -> "Solo"
    }
}

@Composable
fun SelectModeView(
    user: UserEntity,
    tournaments: List<TournamentEntity>,
    onSelectMode: (String) -> Unit,
    onNavigateToWallet: () -> Unit
) {
    val ongoingTotal = remember(tournaments) {
        tournaments.count { it.status != TournamentStatus.COMPLETED }
    }
    val modePairs = remember { ArenaModeCatalog.modes.chunked(2) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, EmberOrange.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "WELCOME, ${user.playerName.uppercase()}",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "$ongoingTotal live & upcoming matches",
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberGold
                        )
                    }
                    Surface(
                        color = SlateSurfaceElevated,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, NeonEmerald.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onNavigateToWallet)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.AccountBalanceWallet,
                                contentDescription = "Wallet",
                                tint = NeonEmerald,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "৳${user.walletBalance.toInt()}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = NeonEmerald
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Select Mode",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
                Surface(
                    color = EmberOrangeContainer,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, EmberOrange.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onSelectMode(ArenaModeCatalog.ALL_KEY) }
                        .testTag("view_all_matches_chip")
                ) {
                    Text(
                        text = "All Matches ($ongoingTotal)",
                        style = MaterialTheme.typography.labelMedium,
                        color = CyberGold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }

        items(modePairs) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { category ->
                    val availableCount = remember(tournaments, category.key) {
                        tournaments.count {
                            it.status != TournamentStatus.COMPLETED &&
                                ArenaModeCatalog.matchesCategory(it, category.key)
                        }
                    }
                    ModeGridCard(
                        category = category,
                        availableCount = availableCount,
                        onClick = { onSelectMode(category.key) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
    }
}

@Composable
private fun ModeGridCard(
    category: ArenaModeCategory,
    availableCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SlateSurface),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, SlateOutline),
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("mode_card_${category.key}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp)
            ) {
                Image(
                    painter = painterResource(id = category.imageRes),
                    contentDescription = category.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Transparent,
                                    Color.Transparent,
                                    SlateSurface.copy(alpha = 0.85f)
                                )
                            )
                        )
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SlateSurfaceElevated)
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$availableCount matches available",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (availableCount > 0) NeonEmerald else TextSecondary,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun FreeFireMatchesView(
    modeKey: String,
    selectedMatchTab: Int,
    onSelectMatchTab: (Int) -> Unit,
    user: UserEntity,
    tournaments: List<TournamentEntity>,
    userRegistrations: List<RegistrationEntity>,
    onBackToModes: () -> Unit,
    onNavigateToWallet: () -> Unit,
    onJoinClick: (TournamentEntity) -> Unit,
    onViewRoomClick: (TournamentEntity, RegistrationEntity) -> Unit,
    onViewMoreClick: (TournamentEntity) -> Unit
) {
    val modeTitle = remember(modeKey) { ArenaModeCatalog.categoryTitle(modeKey) }
    val modeFiltered = remember(tournaments, modeKey) {
        tournaments.filter { ArenaModeCatalog.matchesCategory(it, modeKey) }
    }
    val displayedMatches = remember(modeFiltered, selectedMatchTab) {
        if (selectedMatchTab == 0) {
            modeFiltered.filter { it.status != TournamentStatus.COMPLETED }
        } else {
            modeFiltered.filter { it.status == TournamentStatus.COMPLETED }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
    ) {
        // Sub-header with Back Navigation & Mode Label
        Surface(color = SlateSurface, modifier = Modifier.fillMaxWidth()) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        IconButton(
                            onClick = onBackToModes,
                            modifier = Modifier.testTag("matches_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Select Mode",
                                tint = TextPrimary
                            )
                        }
                        Column {
                            Text(
                                text = "Free Fire Matches",
                                style = MaterialTheme.typography.titleLarge,
                                color = TextPrimary
                            )
                            Text(
                                text = modeTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberGold
                            )
                        }
                    }

                    Surface(
                        color = SlateSurfaceElevated,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, NeonEmerald.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onNavigateToWallet)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.AccountBalanceWallet,
                                contentDescription = "Wallet",
                                tint = NeonEmerald,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "৳${user.walletBalance.toInt()}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = NeonEmerald
                            )
                        }
                    }
                }

                // ONGOING / RESULTS Tabs (matching Screenshot 2)
                Row(modifier = Modifier.fillMaxWidth()) {
                    MatchTabItem(
                        label = "ONGOING",
                        icon = Icons.Default.SportsEsports,
                        selected = selectedMatchTab == 0,
                        onClick = { onSelectMatchTab(0) },
                        modifier = Modifier.weight(1f).testTag("matches_tab_ongoing")
                    )
                    MatchTabItem(
                        label = "RESULTS",
                        icon = Icons.Default.EmojiEvents,
                        selected = selectedMatchTab == 1,
                        onClick = { onSelectMatchTab(1) },
                        modifier = Modifier.weight(1f).testTag("matches_tab_results")
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (displayedMatches.isEmpty()) {
                item {
                    EmptyArenaCard(
                        title = if (selectedMatchTab == 0) {
                            "No Ongoing Matches in $modeTitle"
                        } else {
                            "No Completed Results Yet"
                        },
                        subtitle = if (selectedMatchTab == 0) {
                            "Wait for Admin to schedule a new $modeTitle match or tap Back to try another mode."
                        } else {
                            "Finished matches and prize results will appear here."
                        }
                    )
                }
            } else {
                items(displayedMatches, key = { it.id }) { tournament ->
                    val userReg = userRegistrations.firstOrNull { it.tournamentId == tournament.id }
                    FlcoMatchCard(
                        tournament = tournament,
                        userRegistration = userReg,
                        onJoinClick = { onJoinClick(tournament) },
                        onViewRoomClick = {
                            if (userReg != null) onViewRoomClick(tournament, userReg)
                        },
                        onViewMoreClick = { onViewMoreClick(tournament) }
                    )
                }
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun MatchTabItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) CyberGold else TextSecondary,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) CyberGold else TextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(3.dp)
                .background(if (selected) CyberGold else Color.Transparent)
        )
    }
}

@Composable
private fun FlcoMatchCard(
    tournament: TournamentEntity,
    userRegistration: RegistrationEntity?,
    onJoinClick: () -> Unit,
    onViewRoomClick: () -> Unit,
    onViewMoreClick: () -> Unit
) {
    val joinedCount = tournament.joinedCount
    val maxSlots = tournament.maxSlots.coerceAtLeast(1)
    val remainingPlayers = (maxSlots - joinedCount).coerceAtLeast(0)
    val progress = (joinedCount.toFloat() / maxSlots).coerceIn(0f, 1f)
    val isFull = joinedCount >= maxSlots
    val isCompleted = tournament.status == TournamentStatus.COMPLETED
    val isLive = tournament.status == TournamentStatus.LIVE
    val thumbRes = remember(tournament.mode) { ArenaModeCatalog.imageForTournament(tournament) }
    val typeLabel = remember(tournament.mode) { ArenaModeCatalog.displayTypeLabel(tournament.mode) }

    val footerBg = when {
        isCompleted -> SlateSurfaceHighlight
        isFull || isLive -> CrimsonAlert
        else -> NeonEmerald
    }
    val footerFg = when {
        isCompleted -> TextSecondary
        isFull || isLive -> TextPrimary
        else -> ObsidianBg
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = SlateSurface),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            1.dp,
            when {
                userRegistration != null -> NeonEmerald.copy(alpha = 0.7f)
                isFull || isLive -> CrimsonAlert.copy(alpha = 0.65f)
                else -> SlateOutline
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
    ) {
        Column {
            Column(modifier = Modifier.padding(14.dp)) {
                // Header Row: Thumbnail + Title + DateTime + Joined Badge
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = thumbRes),
                        contentDescription = tournament.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = tournament.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = TextSecondary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = tournament.matchTimeText,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                    if (userRegistration != null) {
                        Surface(
                            color = NeonEmeraldContainer,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, NeonEmerald)
                        ) {
                            Text(
                                text = "#${userRegistration.slotNumber}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = NeonEmerald,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Map & Type Chips Row (matching Screenshot 2)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = NeonEmeraldContainer,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, NeonEmerald.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "Map: ${tournament.mapName}",
                            style = MaterialTheme.typography.labelMedium,
                            color = NeonEmerald,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = SlateSurfaceHighlight,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, CyanTactical.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "Type: $typeLabel",
                            style = MaterialTheme.typography.labelMedium,
                            color = CyanTactical,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (isLive) {
                        Surface(
                            color = CrimsonContainer,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, CrimsonAlert)
                        ) {
                            Text(
                                text = "LIVE",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = CrimsonAlert,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 3-Column Metrics Row: TOTAL PRIZE (+ VIEW MORE) | PER KILL | ENTRY FEE
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "TOTAL PRIZE",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "৳${tournament.prizePool.toInt()}",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = NeonEmerald
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = SlateSurfaceHighlight,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, CyanTactical.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(onClick = onViewMoreClick)
                                .testTag("view_more_button_${tournament.id}")
                        ) {
                            Text(
                                text = "VIEW MORE",
                                style = MaterialTheme.typography.labelSmall,
                                color = CyanTactical,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "PER KILL",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "৳${tournament.perKillReward.toInt()}",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = TextPrimary
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "ENTRY FEE",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (tournament.entryFee <= 0) "FREE" else "৳${tournament.entryFee.toInt()}",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = CyberGold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Progress + Players Need + Action Button Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        LinearProgressIndicator(
                            progress = { progress },
                            color = if (isFull) CrimsonAlert else CyanTactical,
                            trackColor = SlateSurfaceHighlight,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = if (isFull) CrimsonContainer else SlateSurfaceElevated,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (isFull) CrimsonAlert.copy(alpha = 0.5f) else SlateOutline
                                )
                            ) {
                                Text(
                                    text = "$remainingPlayers Players Need",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isFull) CrimsonAlert else TextSecondary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Text(
                                text = "$joinedCount/$maxSlots",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelMedium,
                                color = TextSecondary
                            )
                        }
                    }

                    if (userRegistration != null) {
                        Button(
                            onClick = onViewRoomClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CyberGold,
                                contentColor = ObsidianBg
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("view_room_button_${tournament.id}")
                        ) {
                            Icon(Icons.Default.Key, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("ROOM ID", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(
                            onClick = onJoinClick,
                            enabled = !isFull && !isCompleted,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NeonEmerald,
                                contentColor = ObsidianBg,
                                disabledContainerColor = if (isFull && !isCompleted) CrimsonAlert else SlateSurfaceHighlight,
                                disabledContentColor = if (isFull && !isCompleted) TextPrimary else TextMuted
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 0.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("join_tournament_button_${tournament.id}")
                        ) {
                            Text(
                                text = when {
                                    isCompleted -> "ENDED"
                                    isFull -> "CLOSED"
                                    else -> "JOIN"
                                },
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }

            // Bottom Full-Width Colored Footer Bar (matching Screenshot 2)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(footerBg)
                    .padding(horizontal = 14.dp, vertical = 9.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = null,
                    tint = footerFg,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = when {
                        isCompleted -> "MATCH COMPLETED • VIEW WINNINGS IN MY MATCHES"
                        isLive -> "MATCH IS LIVE • ${tournament.matchTimeText.uppercase()}"
                        isFull -> "SLOTS FULL • STARTS: ${tournament.matchTimeText.uppercase()}"
                        else -> "STARTS: ${tournament.matchTimeText.uppercase()}"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = footerFg,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun MatchDetailsDialog(
    tournament: TournamentEntity,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SlateSurface,
        title = {
            Text(
                text = tournament.title,
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricBox("PRIZE POOL", "৳${tournament.prizePool.toInt()}", NeonEmerald, Modifier.weight(1f))
                    MetricBox("PER KILL", "৳${tournament.perKillReward.toInt()}", CyanTactical, Modifier.weight(1f))
                    MetricBox(
                        "ENTRY",
                        if (tournament.entryFee <= 0) "FREE" else "৳${tournament.entryFee.toInt()}",
                        CyberGold,
                        Modifier.weight(1f)
                    )
                }
                HorizontalDivider(color = SlateOutline)
                Text(
                    text = "Mode: ${tournament.mode} • Map: ${tournament.mapName}",
                    style = MaterialTheme.typography.labelLarge,
                    color = CyberGold
                )
                Text(
                    text = "Schedule: ${tournament.matchTimeText} • Slots: ${tournament.joinedCount}/${tournament.maxSlots}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Surface(
                    color = SlateSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SlateOutline)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                        Text("MATCH RULES & PRIZE BREAKDOWN", style = MaterialTheme.typography.labelSmall, color = CyanTactical)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tournament.rulesSummary.ifBlank {
                                "Standard Fair-Play Tournament Rules apply. No teaming, hacks, or emulators unless specified. Room ID & Password release 10-15 mins before match start."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = EmberOrange)
            ) {
                Text("Close")
            }
        }
    )
}
