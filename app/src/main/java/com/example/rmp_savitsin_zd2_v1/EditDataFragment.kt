package com.example.rmp_savitsin_zd2_v1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import kotlin.random.Random

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [EditDataFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class EditDataFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var tvDay: TextView
    private lateinit var tvWeather: TextView
    private lateinit var etSteps: EditText
    private lateinit var btnSave: Button

    private var day: String = ""
    private var temperature: String = ""
    private var description: String = ""
    private var cityName: String = ""

    private var currentRecord: StepsEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)

            day = it.getString("day", "")
            temperature = it.getString("temperature", "")
            description = it.getString("description", "")
            cityName= it.getString("cityName", "")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_edit_data, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvDay = view.findViewById(R.id.tvDay)
        tvWeather = view.findViewById(R.id.tvWeather)
        etSteps = view.findViewById(R.id.etSteps)
        btnSave = view.findViewById(R.id.btnSave)

        tvDay.text = "День: $day"
        tvWeather.text = "$cityName: $temperature °C, $description"

        val dao = AppDatabase.get(requireContext()).stepsDao()

        val existing = dao.getSteps()
        val steps: Int
        if (existing == null)
        {
            steps = Random.nextInt(0, 20000)
            dao.insert(StepsEntity(id = 1, date = day, steps = steps))
            currentRecord = dao.getSteps()
        }
        else
        {
            steps = existing.steps
            currentRecord = existing
        }
        etSteps.setText(steps.toString())

        btnSave.setOnClickListener {
            val newSteps = etSteps.text.toString().toIntOrNull()
            if (newSteps == null)
            {
                Toast.makeText(requireContext(), "Введите число", Toast.LENGTH_SHORT).show()

                return@setOnClickListener
            }

            val record = currentRecord
            if (record == null)
            {
                dao.insert(StepsEntity(id = 1, date = day, steps = newSteps))
            }
            else
            {
                record.steps = newSteps
                dao.update(record)
            }
            Toast.makeText(requireContext(), "Сохранено", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment EditDataFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            EditDataFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}