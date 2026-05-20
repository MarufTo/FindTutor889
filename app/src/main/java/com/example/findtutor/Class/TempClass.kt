package com.example.findtutor.Class

import android.content.Context
import com.example.findtutor.Model.Message
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.Model.User
import com.example.findtutor.Repository.MessageRepository
import com.example.findtutor.Repository.TuitionPostRepository
import com.example.findtutor.Repository.UserRepository


//data class District(
//    val name: String,
//    val thanas: List<String>
//)
//
//
//data class MyLocation(
//    val division: String,
//    val districts: List<District>
//)
//






class TempClass(private val context: Context) {

    private val userRepository = UserRepository(context)
    private val postRepository = TuitionPostRepository(context)
    private val messageRepository = MessageRepository(context)

    // এখানেও তোমার আগের location data নিয়ে এলাম
    private val locations: List<MyLocation> = listOf(
        MyLocation("Dhaka", listOf(
            District("Dhaka", listOf("Dhanmondi", "Gulshan", "Mirpur", "Uttara", "Motijheel", "Savar")),
            District("Gazipur", listOf("Tongi", "Kaliakair", "Kapasia", "Sreepur")),
            District("Narsingdi", listOf("Palash", "Shibpur", "Belabo", "Raipura")),
            District("Kishoreganj", listOf("Bhairab", "Katiadi", "Karimganj")),
            District("Narayanganj", listOf("Siddhirganj", "Rupganj", "Sonargaon"))
        )),
        MyLocation("Chattogram", listOf(
            District("Chattogram", listOf("Pahartali", "Panchlaish", "Kotwali", "Chandgaon", "Rangunia")),
            District("Cox's Bazar", listOf("Chakaria", "Ukhiya", "Teknaf", "Ramu")),
            District("Bandarban", listOf("Thanchi", "Rowangchhari", "Lama")),
            District("Khagrachhari", listOf("Dighinala", "Mahalchhari", "Lakshmichhari"))
        )),
        MyLocation("Khulna", listOf(
            District("Khulna", listOf("Khalishpur", "Sonadanga", "Daulatpur", "Paikgachha")),
            District("Bagerhat", listOf("Mongla", "Bagerhat Sadar", "Fakirhat", "Rampal")),
            District("Satkhira", listOf("Shyamnagar", "Tala", "Assasuni", "Debhata"))
        )),
        MyLocation("Rajshahi", listOf(
            District("Rajshahi", listOf("Boalia", "Paba", "Godagari", "Tanore")),
            District("Bogra", listOf("Sadar", "Shibganj", "Sherpur", "Dhunat")),
            District("Natore", listOf("Singra", "Gurudaspur", "Bagatipara"))
        )),
        MyLocation("Barishal", listOf(
            District("Barishal", listOf("Babuganj", "Agailjhara", "Mehendiganj", "Muladi")),
            District("Patuakhali", listOf("Bauphal", "Kalapara", "Galachipa", "Dashmina")),
            District("Bhola", listOf("Lalmohan", "Char Fasson", "Tazumuddin"))
        )),
        MyLocation("Sylhet", listOf(
            District("Sylhet", listOf("Beanibazar", "Balaganj", "Kanaighat", "Zakiganj")),
            District("Moulvibazar", listOf("Sreemangal", "Kulaura", "Juri")),
            District("Habiganj", listOf("Madhabpur", "Bahubal", "Nabiganj")),
            District("Sunamganj", listOf("Chhatak", "Jagannathpur", "Derai"))
        )),
        MyLocation("Rangpur", listOf(
            District("Rangpur", listOf("Kaunia", "Gangachara", "Mithapukur", "Pirganj")),
            District("Thakurgaon", listOf("Ranisankail", "Haripur", "Pirganj")),
            District("Kurigram", listOf("Ulipur", "Chilmari", "Nageshwari")),
            District("Gaibandha", listOf("Gobindaganj", "Sundarganj", "Saghata"))
        )),
        MyLocation("Mymensingh", listOf(
            District("Mymensingh", listOf("Trishal", "Muktagachha", "Ishwarganj", "Bhaluka")),
            District("Netrokona", listOf("Durgapur", "Purbadhala", "Madan")),
            District("Jamalpur", listOf("Dewanganj", "Melandaha", "Islampur")),
            District("Sherpur", listOf("Nakla", "Nalitabari", "Jhenaigati"))
        ))
    )

    fun setFirstTimeData() {
        if (PrefManager.isFirstTime(context)) {
            setUser()
            setTuitionPost()
            setMessage()
        }
    }

    private val userList = mutableListOf<User>()

    private fun setUser() {
        val names = listOf(
            "Siam Hasan", "Tahiya Akter", "Rahim Uddin", "Anika Chowdhury",
            "Rafiq Ahmed", "Tania Akter", "Jasim Uddin", "Fariha Islam"
        )
        val emails = listOf(
            "siam@gmail.com", "tahiya@gmail.com", "rahim@gmail.com", "anika@gmail.com",
            "rafiq@gmail.com", "tania@gmail.com", "jasim@gmail.com", "fariha@gmail.com"
        )

        for (i in names.indices) {
            val user = User().apply {
                setFullName(names[i])
                setEmail(emails[i])
                setPhone("0170000000${i}")
                setPassword("123456")
                setRole("student")
                setProfilePic("")
            }
            userRepository.insertUser(user)
            userList.add(userRepository.getUserByEmail(emails[i])!!)
        }
    }

    private fun setTuitionPost() {
        val genders = listOf("All", "Male", "Female")
        val curriculums = listOf("Bengali-Medium", "Madrasa-Medium", "English-Version", "English-Cambridge")

        for (user in userList) {
            for (i in 1..20) {
                val division = locations.random()
                val district = division.districts.random()
                val thana = district.thanas.random()

                val post = TuitionPost().apply {
                    setPosterId(user.getUserId()!!.toInt())
                    setTitle("Tuition Post $i for ${user.getFullName()}")
                    setDescription("Description of tuition post $i")
                    setTutorGender(genders.random())
                    setPhone(user.getPhone().toString())
                    setCurriculumType(curriculums.random())
                    setBudget(3000.0 + (1000..10000).random())
                    setDivision(division.division)
                    setDistrict(district.name)
                    setThana(thana)
                    setArea("Area $i")
                    setStatus("active")
                    setCreatedAt(System.currentTimeMillis())
                }
                postRepository.insertPost(post)
            }
        }
    }

    private fun setMessage() {
        for (i in userList.indices) {
            val sender = userList[i]
            for (j in userList.indices) {
                if (i == j) continue
                val receiver = userList[j]
                val messageCount = (2..3).random()
                for (k in 1..messageCount) {
                    val content = "Message $k from ${sender.getFullName()} to ${receiver.getFullName()}"
                    val message = Message().apply {
                        setSenderId(sender.getUserId()!!)
                        setReceiverId(receiver.getUserId()!!)
                        setContent(content)
                        setType("text")
                        setTimestamp(System.currentTimeMillis())
                        setStatus("sent")
                    }
                    messageRepository.sendMessage(message)
                }
            }
        }
    }
}
