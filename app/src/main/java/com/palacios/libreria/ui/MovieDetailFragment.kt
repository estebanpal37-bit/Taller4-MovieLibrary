package com.palacios.libreria.ui

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.palacios.libreria.databinding.FragmentMovieDetailBinding
import com.palacios.libreria.db.AppDatabase
import com.palacios.libreria.repository.MovieRepository
import com.palacios.libreria.viewmodel.MovieViewModel
import com.palacios.libreria.viewmodel.MovieViewModelFactory

class MovieDetailFragment : Fragment() {

    private var _binding: FragmentMovieDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MovieViewModel
    private val args: MovieDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = AppDatabase.getInstance(requireContext()).movieDao()
        val repository = MovieRepository(dao)
        viewModel = ViewModelProvider(this, MovieViewModelFactory(repository))
            .get(MovieViewModel::class.java)

        viewModel.loadMovie(args.movieId)

        viewModel.selectedMovie.observe(viewLifecycleOwner) { movie ->
            movie ?: return@observe
            binding.tvTitle.text = movie.title
            binding.tvYear.text = "Año: ${movie.year}"
            binding.tvGenre.text = "Género: ${movie.genre}"
            binding.tvRating.text = "Rating: ${movie.rating}"
            binding.tvWatched.text =
                if (movie.watched) "Estado: Vista" else "Estado: No vista"

            binding.btnToggleWatched.text =
                if (movie.watched) "Marcar como NO vista" else "Marcar como vista"

            binding.btnToggleWatched.setOnClickListener {
                viewModel.update(movie.copy(watched = !movie.watched))
            }

            binding.btnEdit.setOnClickListener {
                val action = MovieDetailFragmentDirections
                    .actionDetailToEdit(movieId = movie.id)
                findNavController().navigate(action)
            }

            binding.btnDelete.setOnClickListener {
                viewModel.delete(movie)
                findNavController().popBackStack()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}