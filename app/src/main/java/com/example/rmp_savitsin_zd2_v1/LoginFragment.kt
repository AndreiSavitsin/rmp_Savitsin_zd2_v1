package com.example.rmp_savitsin_zd2_v1

import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.FragmentTransaction
import com.google.gson.Gson

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [LoginFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class LoginFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var buttonLogin: Button

    private lateinit var login: EditText
    private lateinit var pass: EditText

    private lateinit var preferences: SharedPreferences
    private lateinit var ed: SharedPreferences.Editor

    var PREFS_FILE = "Account"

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
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        buttonLogin = view.findViewById(R.id.btnLogin)

        buttonLogin.setOnClickListener {
            Login(view)
        }
    }

    fun Login(view: View)
    {
        login = view.findViewById(R.id.loginInput)
        pass = view.findViewById(R.id.passInput)

        var account: Account = Account(login.text.toString(), pass.text.toString())

        preferences = requireActivity().getSharedPreferences(PREFS_FILE, MODE_PRIVATE)
        ed = preferences.edit()

        if (login.text.toString() == "" || pass.text.toString() == "") {
            val alert = AlertDialog.Builder(requireContext())
                .setTitle("Ошибка")
                .setMessage("Введите логин и пароль")
                .setPositiveButton("OK",null)
                .create()
                .show()
            return
        }

        if (pass.text.length < 8)
        {
            val alert = AlertDialog.Builder(requireContext())
                .setTitle("Ошибка")
                .setMessage("Длина пароля должна быть >= 8")
                .setPositiveButton("OK",null)
                .create()
                .show()
            return
        }

        // Достаем сохраненный аккаунт из SharedPreferences
        val savedJson: String? = preferences.getString("account", null)
        var savedAccount: Account? = null
        if (savedJson != null) {
            savedAccount = Gson().fromJson(savedJson, Account::class.java)
        }

        // Если аккаунта нет — сохраняем его
        if (savedAccount == null) {
            val JSONAccount = Gson().toJson(account)
            ed.putString("account", JSONAccount)
            ed.apply()

            nextFragment()
        }
        else {
            // Если аккаунт есть — проверяем совпадение логина и пароля
            if (account.login == savedAccount.login && account.pass == savedAccount.pass) {
                nextFragment()
            } else {
                val alert = AlertDialog.Builder(requireContext())
                    .setTitle("Ошибка")
                    .setMessage("Неправильный логин или пароль")
                    .setPositiveButton("OK",null)
                    .create()
                    .show()
            }
        }
    }

    fun nextFragment()
    {
        val fragmentTransaction: FragmentTransaction = parentFragmentManager.beginTransaction()

        fragmentTransaction.replace(R.id.fragment_container_view, MenuFragment())
        fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment LoginFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            LoginFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}