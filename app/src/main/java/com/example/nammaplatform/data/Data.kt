package com.example.nammaplatform.data

data class Station(
    val id: String,
    val name: String,
    val kannada: String
)

data class Coach(
    val type: String,
    val label: String
)

data class Train(
    val number: String,
    val name: String,
    val kannadaName: String,
    val time: String,
    val platform: String,
    val type: String,
    val status: String,
    val coaches: List<String>
)

object StationData {
    val STATIONS = listOf(
        Station("SBC", "KSR Bengaluru", "ಕೆ.ಎಸ್.ಆರ್ ಬೆಂಗಳೂರು"),
        Station("MYS", "Mysuru Junction", "ಮೈಸೂರು ಜಂಕ್ಷನ್"),
        Station("MAJN", "Mangaluru Junction", "ಮಂಗಳೂರು ಜಂಕ್ಷನ್"),
        Station("UBL", "Hubballi Junction", "ಹುಬ್ಬಳ್ಳಿ ಜಂಕ್ಷನ್"),
        Station("DVG", "Davangere", "ದಾವಣಗೆರೆ"),
        Station("HAS", "Hassan Junction", "ಹಾಸನ ಜಂಕ್ಷನ್"),
        Station("SHV", "Shivamogga Town", "ಶಿವಮೊಗ್ಗ ಟೌನ್"),
        Station("BAY", "Ballari Junction", "ಬಳ್ಳಾರಿ ಜಂಕ್ಷನ್"),
        Station("CTA", "Chitradurga", "ಚಿತ್ರದುರ್ಗ"),
        Station("GOK", "Gokak Road", "ಗೋಕಾಕ್ ರೋಡ್"),
        Station("BJP", "Vijayapura", "ವಿಜಯಪುರ"),
        Station("RC", "Raichur", "ರಾಯಚೂರು"),
        Station("SMET", "Shimoga Town", "ಶಿವಮೊಗ್ಗ ನಗರ"),
        Station("RRB", "Birur Junction", "ಬೀರೂರು ಜಂಕ್ಷನ್"),
        Station("ASK", "Arsikere Junction", "ಅರಸೀಕೆರೆ ಜಂಕ್ಷನ್"),
        Station("TK", "Tumakuru", "ತುಮಕೂರು"),
        Station("HVR", "Haveri", "ಹಾವೇರಿ"),
        Station("BWT", "Bangarapet Junction", "ಬಂಗಾರಪೇಟೆ")
    )
}

object TrainData {
    val TRAINS = listOf(
        Train("16575", "Gommateshwara Exp", "ಗೊಮ್ಮಟೇಶ್ವರ ಎಕ್ಸ್ ಪ್ರೆಸ್", "10:45 AM", "2", "express", "On Time", listOf("ENG", "GEN", "SL", "SL", "SL", "LAD", "GEN", "GD")),
        Train("16515", "Karwar Express", "ಕಾರವಾರ ಎಕ್ಸ್ ಪ್ರೆಸ್", "11:20 AM", "1", "express", "On Time", listOf("ENG", "GEN", "GEN", "S1", "S2", "S3", "A1", "B1", "GEN", "GD")),
        Train("07378", "Mangaluru Passenger", "ಮಂಗಳೂರು ಪ್ಯಾಸೆಂಜರ್", "01:15 PM", "1", "passenger", "On Time", listOf("ENG", "GEN", "GEN", "GEN", "GEN", "GD")),
        Train("12134", "Mangaluru Exp", "ಮಂಗಳೂರು ಎಕ್ಸ್ ಪ್ರೆಸ್", "02:45 PM", "1", "superfast", "Delayed 10m", listOf("ENG", "G1", "S1", "S2", "B1", "B2", "A1", "G2", "GD"))
    )
    
    val COACH_TYPES = mapOf(
        "ENG" to CoachInfo("ಇಂಜಿನ್", "#1E293B"),
        "GEN" to CoachInfo("ಸಾಮಾನ್ಯ", "#FACC15"),
        "LAD" to CoachInfo("ಮಹಿಳೆಯರು", "#DB2777"),
        "SL" to CoachInfo("ಸ್ಲೀಪರ್", "#059669"),
        "S" to CoachInfo("ಸ್ಲೀಪರ್", "#059669"),
        "B" to CoachInfo("೩ ಎಸಿ", "#7C3AED"),
        "3AC" to CoachInfo("೩ ಎಸಿ", "#7C3AED"),
        "A" to CoachInfo("೨ ಎಸಿ", "#DB2777"),
        "H" to CoachInfo("೧ ಎಸಿ", "#EA580C"),
        "GD" to CoachInfo("ಗಾರ್ಡ್", "#475569")
    )
}

data class CoachInfo(val name: String, val color: String)
