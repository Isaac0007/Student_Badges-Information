package ug.ac.ndejje.mobile_progrmming_2026

import androidx.compose.runtime.mutableStateListOf

class StudentProvider {
    companion object {
        val studentList = mutableStateListOf(
            Student(1, "Akello Stellamaris", "24/2/314/001", "BIT", R.drawable.female_1, false),
            Student(2, "Kirya James", "24/2/314/002", "BCS", R.drawable.male_1, false),
            Student(3, "Mbabazi Joan", "24/2/314/003", "BIT", R.drawable.female_2, true),
            Student(4, "Kato Johnmary", "24/2/314/004", "BSE", R.drawable.male_2, false),

            Student(5, "Priyanka Jonas", "24/1/306/001", "BCS", R.drawable.female_5, true),
            Student(6, "Nambi Mary", "24/2/306/002", "BCS", R.drawable.female__6, true),
            Student(7, "Moga Musa", "24/2/306/003", "BSE", R.drawable.male_3, false),
            Student(8, "Matt Damon", "24/2/306/004", "BIT", R.drawable.male_4, false),
            Student(9, "Lin Xing", "24/2/306/005", "BCS", R.drawable.male_5, true),
            Student(10, "Kireka Diana", "24/2/306/006", "BIT", R.drawable.female_3, true)
        )
        fun toggleverification(studentid: Int){
            val index=studentList.indexOfFirst { it.id==studentid }
            if (index!=-1){
                val currentStudent=studentList[
                    index]
                studentList[index]=currentStudent.copy(isVerified = !currentStudent.isVerified)
            }
        }
    }
}
