package com.holdemgto.app.data.db

import androidx.room.Entity

@Entity(
    tableName = "preflop_spots",
    primaryKeys = ["stackBb", "position", "scenario", "handLabel"]
)
data class PreflopSpotEntity(
    val stackBb: Int,
    val position: String,
    val scenario: String,
    val handLabel: String,
    val row: Int,
    val col: Int,
    val highRankIdx: Int,
    val lowRankIdx: Int,
    val handType: String,
    val combos: Int,
    val raiseFreq: Float,
    val callFreq: Float,
    val foldFreq: Float,
    val note: String
)
