package com.example.appnavigation

object Datasource {
    fun loadColleges(): List<College> = listOf(
        College("Florida Gators", R.drawable.image1),
        College("St. John's Red Storm", R.drawable.image2),
        College("Texas Tech Red Raiders", R.drawable.image3),
        College("Minnesota Golden Gophers", R.drawable.image4),
        College("Memphis Tigers", R.drawable.image5),
        College("Missouri Tigers", R.drawable.image6),
        College("Kansas Jayhawks", R.drawable.image7),
        College("UConn Huskies", R.drawable.image8),
        College("Oklahoma Sooners", R.drawable.image9),
        College("Arkansas Razorbacks", R.drawable.image10),
        College("Denver Pioneers", R.drawable.image11),
        College("Colorado State Rams", R.drawable.image12),
        College("GCU", R.drawable.image13),
        College("UNC Wilmington Seahawks", R.drawable.image14),
        College("Oregon Ducks", R.drawable.image15),
        College("Norfolk State Spartans", R.drawable.image16)
    )
}