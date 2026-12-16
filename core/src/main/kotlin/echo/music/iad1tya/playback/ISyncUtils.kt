package com.morqvent.app.playback

import com.morqvent.app.db.entities.SongEntity

interface ISyncUtils {
  fun likeSong(song: SongEntity)
}
