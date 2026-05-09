package com.palacios.libreria.ui

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.palacios.libreria.databinding.FragmentMovieEditBinding
import com.palacios.libreria.db.AppDatabase
import com.palacios.libreria.model.Movie
import com.palacios.libreria.repository.MovieRepository
import com.palacios.libreria.viewmodel.MovieViewModel
import com.palacios.libreria.viewmodel.MovieViewModelFactory

class MovieEditFragment : Fragment() {

    private var _binding: FragmentMovieEditBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MovieViewModel
    private val args: MovieEditFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = AppDatabase.getInstance(requireContext()).movieDao()
        val repository = MovieRepository(dao)
        viewModel = ViewModelProvider(this, MovieViewModelFactory(repository))
            .get(MovieViewModel::class.java)

        val movieId = args.movieId

        if (movieId != -1) {
            viewModel.loadMovie(movieId)
            viewModel.selectedMovie.observe(viewLifecycleOwner) { movie ->
                movie ?: return@observe
                binding.etTitle.setText(movie.title)
                binding.etYear.setText(movie.year.toString())
                binding.etGenre.setText(movie.genre)
                binding.etRating.setText(movie.rating.toString())
                binding.cbWatched.isChecked = movie.watched
            }
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val yearText = binding.etYear.text.toString().trim()
            val genre = binding.etGenre.text.toString().trim()
            val ratingText = binding.etRating.text.toString().trim()
            val watched = binding.cbWatched.isChecked

            if (title.isEmpty() || yearText.isEmpty() || genre.isEmpty() || ratingText.isEmpty()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val movie = Movie(
                id = if (movieId == -1) 0 else movieId,
                title = title,
                year = yearText.toInt(),
                genre = genre,
                rating = ratingText.toFloat(),
                watched = watched
            )

            if (movieId == -1) viewModel.insert(movie)
            else viewModel.update(movie)

            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}