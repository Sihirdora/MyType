package com.example.mytype

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog

// =======================================================
// DATA PERTANYAAN (MODEL)
// Diletakkan DI LUAR kelas QuizActivity
// =======================================================
data class Question(
    val id: Int,
    val text: String,
    val optionA: String,
    val optionB: String,
    val dimension: Char // 'E', 'S', 'T', atau 'J'
)

object QuizData {
    // Data pertanyaan tetap sama
    val questions = listOf(
        Question(1, "Saat akhir pekan, Anda lebih memilih:", "Menghabiskan waktu bersama banyak orang (E).", "Bersantai sendiri atau dengan satu orang terdekat (I).", 'E'),
        Question(2, "Saat rapat atau diskusi, Anda cenderung:", "Berbicara dan berbagi ide dengan antusias (E).", "Mendengarkan dan berpikir sebelum berbicara (I).", 'E'),
        Question(3, "Anda lebih fokus pada:", "Fakta, detail, dan apa yang ada di sini dan saat ini (S).", "Ide besar, konsep, dan kemungkinan masa depan (N).", 'S'),
        Question(4, "Anda paling sering dianggap sebagai orang yang:", "Praktis dan realistis (S).", "Imajinatif dan inovatif (N).", 'S'),
        Question(5, "Saat membuat keputusan penting, Anda lebih mengandalkan:", "Logika, analisis objektif, dan konsistensi (T).", "Nilai-nilai pribadi, perasaan, dan dampak pada orang lain (F).", 'T'),
        Question(6, "Dalam situasi konflik, Anda cenderung:", "Kritis dan tegas (T).", "Penuh empati dan berusaha mencari harmoni (F).", 'T'),
        Question(7, "Gaya kerja Anda yang paling nyaman adalah:", "Terstruktur, terencana, dan suka menyelesaikan hal tepat waktu (J).", "Fleksibel, spontan, dan menyesuaikan diri dengan situasi baru (P).", 'J'),
        Question(8, "Saat bepergian, Anda lebih suka:", "Memiliki jadwal dan rencana perjalanan yang jelas (J).", "Membiarkan semuanya mengalir dan melihat apa yang terjadi (P).", 'J')
    )
}


// =======================================================
// LOGIKA UTAMA KUIS (CONTROLLER)
// =======================================================
class QuizActivity : AppCompatActivity() {

    // Deklarasi View Kuis
    private lateinit var tvQuestionNumber: TextView
    private lateinit var tvQuestionText: TextView
    private lateinit var radioGroupOptions: RadioGroup
    private lateinit var rbOptionA: RadioButton
    private lateinit var rbOptionB: RadioButton
    private lateinit var btnNext: Button

    // Variabel Logika Kuis
    private var currentQuestionIndex = 0
    private val questions = QuizData.questions
    private val scores = mutableMapOf('E' to 0, 'S' to 0, 'T' to 0, 'J' to 0)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memuat layout kuis yang baru
        setContentView(R.layout.activity_quiz)

        // Inisialisasi View Kuis
        tvQuestionNumber = findViewById(R.id.tv_question_number)
        tvQuestionText = findViewById(R.id.tv_question_text)
        radioGroupOptions = findViewById(R.id.radio_group_options)
        rbOptionA = findViewById(R.id.rb_option_a)
        rbOptionB = findViewById(R.id.rb_option_b)
        btnNext = findViewById(R.id.btn_next)

        displayQuestion()

        radioGroupOptions.setOnCheckedChangeListener { _, checkedId ->
            btnNext.isEnabled = checkedId != -1
        }

        btnNext.setOnClickListener {
            processAnswer()
            currentQuestionIndex++

            if (currentQuestionIndex < questions.size) {
                displayQuestion()
            } else {
                showResult()
            }
        }
    }

    private fun displayQuestion() {
        val question = questions[currentQuestionIndex]
        tvQuestionNumber.text = "Pertanyaan ${currentQuestionIndex + 1}/${questions.size}"
        tvQuestionText.text = question.text
        rbOptionA.text = question.optionA
        rbOptionB.text = question.optionB

        radioGroupOptions.clearCheck()
        btnNext.isEnabled = false
    }

    private fun processAnswer() {
        val currentQuestion = questions[currentQuestionIndex]
        val checkedId = radioGroupOptions.checkedRadioButtonId

        if (checkedId == rbOptionA.id) {
            scores[currentQuestion.dimension] = scores[currentQuestion.dimension]!! + 1
        }
    }

    private fun showResult() {
        // Asumsi 2 soal per dimensi (Total 8 soal)
        val totalPerDimension = questions.size / 4

        val scoreE = scores['E']!!
        val scoreS = scores['S']!!
        val scoreT = scores['T']!!
        val scoreJ = scores['J']!!

        val char1 = if (scoreE > totalPerDimension/2) 'E' else 'I'
        val char2 = if (scoreS > totalPerDimension/2) 'S' else 'N'
        val char3 = if (scoreT > totalPerDimension/2) 'T' else 'F'
        val char4 = if (scoreJ > totalPerDimension/2) 'J' else 'P'

        val personalityType = "$char1$char2$char3$char4"
        val description = getPersonalityDescription(personalityType)

        // Menampilkan hasil
        AlertDialog.Builder(this)
            .setTitle("Hasil Tes Kepribadian Anda")
            .setMessage("Tipe Kepribadian Anda adalah:\n\n$personalityType \n\n***\nDeskripsi Singkat:\n$description")
            .setPositiveButton("Selesai") { dialog, _ ->
                dialog.dismiss()
                finish()
            }
            .setCancelable(false)
            .show()
    }

    private fun getPersonalityDescription(type: String): String {
        return when (type) {
            "ESTJ" -> "Eksekutif: Pemimpin yang efisien, terorganisir, dan pekerja keras."
            "INFP" -> "Mediator: Pribadi yang idealis, ingin tahu, dan mencari makna."
            "ISTJ" -> "Logistik: Individu yang praktis, fokus pada fakta, dan bertanggung jawab."
            "ENFJ" -> "Protagonis: Karismatik, menginspirasi, dan motivator alami."
            "ISTP" -> "Virtuoso: Eksperimentalis yang logis dan handal dalam alat."
            "ESFJ" -> "Konsul: Sangat peduli, sosial, dan pendukung."
            "ENTP" -> "Pendebat: Cerdas, berani, dan suka beradu argumen."
            else -> "Tipe kepribadian teridentifikasi ($type), namun deskripsi singkat belum tersedia."
        }
    }
}