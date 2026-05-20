package com.example.findtutor.Class

import java.text.SimpleDateFormat
import java.util.*

object DateTimeHelper {

    fun formatTimestampUserList(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp

        val messageDate = Calendar.getInstance().apply { timeInMillis = timestamp }
        val today = Calendar.getInstance()
        val yesterday = Calendar.getInstance().apply { add(Calendar.DATE, -1) }

        return when {
            diff < 60 * 1000 -> {
                // less than 1 minute
                "few seconds ago"
            }
            diff < 60 * 60 * 1000 -> {
                // less than 1 hour → X minutes ago
                val minutes = (diff / 60000).toInt()
                "$minutes minute${if (minutes > 1) "s" else ""} ago"
            }
            isSameDay(messageDate, today) -> {
                // Today → HH:mm
                val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
                sdf.format(Date(timestamp))
            }
            isSameDay(messageDate, yesterday) -> {
                // Yesterday
                "Yesterday"
            }
            isWithinWeek(messageDate, today) -> {
                // Within last 7 days → day name
                val sdf = SimpleDateFormat("EEE", Locale.getDefault())
                sdf.format(Date(timestamp))
            }
            isSameYear(messageDate, today) -> {
                // Within current year → MMM dd
                val sdf = SimpleDateFormat("MMM dd", Locale.getDefault())
                sdf.format(Date(timestamp))
            }
            else -> {
                // Older → MMM dd, yyyy
                val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                sdf.format(Date(timestamp))
            }
        }
    }


    fun formatPostDateTime(timestamp: Long): String {
        return try {
            val date = java.util.Date(timestamp)
            val outputFormat = java.text.SimpleDateFormat("dd MMM yyyy h:mm a", java.util.Locale.getDefault())
            outputFormat.format(date)
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    // Helper functions
    private fun isSameDay(cal1: Calendar, cal2: Calendar) =
        cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)

    private fun isSameYear(cal1: Calendar, cal2: Calendar) =
        cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)

    private fun isWithinWeek(messageDate: Calendar, today: Calendar): Boolean {
        val diff = today.timeInMillis - messageDate.timeInMillis
        val oneWeekMillis = 7 * 24 * 60 * 60 * 1000L
        return diff in (24 * 60 * 60 * 1000L + 1) until oneWeekMillis
    }
}
