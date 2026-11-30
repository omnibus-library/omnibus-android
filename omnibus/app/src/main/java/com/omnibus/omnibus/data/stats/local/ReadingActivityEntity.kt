package com.omnibus.omnibus.data.stats.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.omnibus.omnibus.data.libraries.local.LibraryEntity

/**
 * A row of the `reading_activity` table: a library's last loaded reading activity. Deleting the library deletes it.
 *
 * @property username Who the activity was loaded for. It is only read back while the library is signed in to them.
 * @property asOfDay The chart's last day, in days since 1970-01-01.
 * @property days The chart's active days as a JSON object from day to seconds. They are only read and written together.
 */
@Entity(
    tableName = "reading_activity",
    foreignKeys = [
        ForeignKey(
            entity = LibraryEntity::class,
            parentColumns = ["id"],
            childColumns = ["library_id"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
)
data class ReadingActivityEntity(
    @PrimaryKey @ColumnInfo(name = "library_id") val libraryId: String,
    val username: String,
    @ColumnInfo(name = "as_of_day") val asOfDay: Long,
    @ColumnInfo(name = "busiest_day_seconds") val busiestDaySeconds: Long,
    val days: String,
)
