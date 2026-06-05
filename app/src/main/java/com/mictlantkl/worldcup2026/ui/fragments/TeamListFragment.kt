package com.mictlantkl.worldcup2026.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.mictlantkl.worldcup2026.R
import com.mictlantkl.worldcup2026.data.model.TeamWrapper
import com.mictlantkl.worldcup2026.databinding.FragmentTeamListBinding
import com.mictlantkl.worldcup2026.ui.adapters.TeamAdapter
import com.mictlantkl.worldcup2026.ui.viewmodels.TeamListViewModel
import com.mictlantkl.worldcup2026.util.NetworkUtils

class TeamListFragment : Fragment() {
    private var _binding: FragmentTeamListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TeamListViewModel by viewModels()
    private lateinit var adapter: TeamAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeamListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = TeamAdapter { teamWrapper ->
            // Al tocar un equipo, abrimos SquadFragment
            val fragment = SquadFragment.newInstance(
                teamWrapper.team.id,
                teamWrapper.team.name
            )
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }

        binding.recyclerTeams.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@TeamListFragment.adapter
        }

        // Observadores
        viewModel.teams.observe(viewLifecycleOwner) { teams ->
            adapter.submitList(teams)
        }

        viewModel.error.observe(viewLifecycleOwner) { message ->
            binding.tvError.text = message
            binding.tvError.visibility = View.VISIBLE
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        // Verificar conexión antes de cargar
        if (NetworkUtils.isNetworkAvailable(requireContext())) {
            viewModel.fetchTeams()
        } else {
            binding.tvError.text = getString(R.string.no_network)
            binding.tvError.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}