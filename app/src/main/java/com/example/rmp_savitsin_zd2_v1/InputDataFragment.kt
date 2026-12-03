package com.example.rmp_savitsin_zd2_v1

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [InputDataFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class InputDataFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var buttonToKnow: Button
    private lateinit var daySpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_input_data, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        buttonToKnow = view.findViewById(R.id.btnToKnow)
        daySpinner = view.findViewById(R.id.daySpinner)

        buttonToKnow.setOnClickListener {
            val selectedDay = daySpinner.selectedItem.toString()

            fetchWeather("Ekaterinburg") { cityName, temp, desc ->
                val args = Bundle().apply {
                    putString("day", selectedDay)
                    putString("temperature", temp.toString())
                    putString("description", desc)
                    putString("cityName", cityName)
                }

                val editDataFragment = EditDataFragment()
                editDataFragment.arguments = args

                val fragmentTransaction = parentFragmentManager.beginTransaction()
                fragmentTransaction.replace(R.id.fragment_container_view, editDataFragment)
                fragmentTransaction.addToBackStack(null)
                fragmentTransaction.commit()
            }
        }
    }

    private fun fetchWeather(city: String, onSuccess: (String, Double, String) -> Unit) {
        val key = "d0c0a652bf02e353202a79fc1f774e92"
        val url = "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=$key&units=metric&lang=ru"

        val queue = Volley.newRequestQueue(requireContext())
        val request = StringRequest(
            Request.Method.GET, url,
            { response ->
                try {
                    val obj = JSONObject(response)
                    val cityName = obj.getString("name")
                    val description = obj.getJSONArray("weather").getJSONObject(0).getString("description")
                    val temp = obj.getJSONObject("main").getDouble("temp")
                    onSuccess(cityName, temp, description)
                } catch (e: Exception) {
                    Log.e("MyLog", "Parse error", e)
                    Toast.makeText(requireContext(), "Ошибка данных", Toast.LENGTH_SHORT).show()
                }
            },
            {
                Log.e("MyLog", "Volley error", it)
                Toast.makeText(requireContext(), "Ошибка запроса", Toast.LENGTH_SHORT).show()
            }
        )
        queue.add(request)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment InputDataFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            InputDataFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}