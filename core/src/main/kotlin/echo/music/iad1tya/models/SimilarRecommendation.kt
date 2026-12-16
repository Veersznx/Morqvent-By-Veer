package com.morqvent.app.models

import com.music.innertube.models.YTItem
import com.morqvent.app.db.entities.LocalItem

data class SimilarRecommendation(
  val title: LocalItem,
  val items: List<YTItem>,
)
