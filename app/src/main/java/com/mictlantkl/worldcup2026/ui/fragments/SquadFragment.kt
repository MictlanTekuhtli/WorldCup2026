package com.mictlantkl.worldcup2026.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.mictlantkl.worldcup2026.R
import com.mictlantkl.worldcup2026.databinding.FragmentSquadBinding
import com.mictlantkl.worldcup2026.ui.adapters.PlayerAdapter
import com.mictlantkl.worldcup2026.ui.viewmodels.SquadViewModel
import com.mictlantkl.worldcup2026.util.NetworkUtils

class SquadFragment : Fragment() {
    private var _binding: FragmentSquadBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SquadViewModel by viewModels()
    private lateinit var adapter: PlayerAdapter
    private var teamId: Int = -1
    private var teamName: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Avisar al sistema que este fragment tiene un menú (la flecha de atrás)
        setHasOptionsMenu(true)
        arguments?.let {
            teamId = it.getInt(ARG_TEAM_ID)
            teamName = it.getString(ARG_TEAM_NAME, "")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSquadBinding.inflate(inflater, container, false)
        return binding.root
    }

    // Habilitar la flecha de atrás en la ActionBar
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Activar el botón "up" en la ActionBar
        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.tvTeamName.text = teamName

        // Observar la información del equipo para cargar la bandera
        viewModel.teamInfo.observe(viewLifecycleOwner) { team ->
            binding.tvTeamName.text = team.name
            // Cargar bandera con Glide
            Glide.with(this)
                .load(team.logo)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.imageTeamFlag)
        }

        binding.tvTeamName.text = teamName

        adapter = PlayerAdapter()
        binding.recyclerPlayers.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@SquadFragment.adapter
        }

        viewModel.teamInfo.observe(viewLifecycleOwner) { team ->
            binding.tvTeamName.text = team.name
        }

        viewModel.players.observe(viewLifecycleOwner) { players ->
            adapter.submitList(players)
        }

        viewModel.error.observe(viewLifecycleOwner) { message ->
            binding.tvError.text = message
            binding.tvError.visibility = View.VISIBLE
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        if (NetworkUtils.isNetworkAvailable(requireContext())) {
            viewModel.fetchSquad(teamId)
        } else {
            binding.tvError.text = getString(R.string.no_network)
            binding.tvError.visibility = View.VISIBLE
        }
    }
    // Manejar el clic en la flecha de atrás
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                // Navegar hacia atrás (pop del backstack)
                parentFragmentManager.popBackStack()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Restaurar el estado de la ActionBar cuando salgamos de este fragmento
        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(false)
        _binding = null
    }

    companion object {
        private const val ARG_TEAM_ID = "team_id"
        private const val ARG_TEAM_NAME = "team_name"

        fun newInstance(teamId: Int, teamName: String): SquadFragment {
            return SquadFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_TEAM_ID, teamId)
                    putString(ARG_TEAM_NAME, teamName)
                }
            }
        }
    }
}