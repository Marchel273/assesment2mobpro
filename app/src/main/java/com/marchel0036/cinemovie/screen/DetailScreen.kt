package com.marchel0036.cinemovie.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.marchel0036.cinemovie.R
import com.marchel0036.cinemovie.model.Movie
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavHostController,
    viewModel: MainViewModel,
    id: Long? = null
) {
    var title by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }

    var titleError by remember { mutableStateOf(false) }
    var genreError by remember { mutableStateOf(false) }
    var ratingError by remember { mutableStateOf(false) }

    var showDialog by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        if (id == null) return@LaunchedEffect
        val movie = viewModel.getMovieById(id)
        if (movie != null) {
            title = movie.title
            genre = movie.genre
            rating = movie.rating
        }
    }

    Scaffold(

        snackbarHost = { SnackbarHost(snackbarHostState) },

        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text(text = if (id == null) "Tambah Movie" else "Edit Movie")
                },
                actions = {
                    if (id != null) {
                        IconButton(
                            onClick = {
                                showDialog = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {

                    titleError = title.isBlank()
                    genreError = genre.isBlank()
                    ratingError = rating.isBlank()

                    if (titleError || genreError || ratingError) {

                        scope.launch {
                            snackbarHostState.showSnackbar("Data tidak boleh kosong!")
                        }
                        return@FloatingActionButton
                    }


                    if (id == null) {
                        viewModel.insert(
                            title = title,
                            genre = genre,
                            rating = rating,
                            imageResId = R.drawable.movie1
                        )
                    } else {
                        viewModel.update(
                            Movie(
                                id = id,
                                title = title,
                                genre = genre,
                                rating = rating,
                                imageResId = R.drawable.movie1
                            )
                        )
                    }
                    navController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = Icons.Outlined.Check,
                    contentDescription = "Save"
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    if (titleError) titleError = false
                },
                label = { Text(text = "Movie Title") },
                isError = titleError,
                supportingText = {
                    if (titleError) Text(
                        text = stringResource(R.string.judul_kosong),
                        color = MaterialTheme.colorScheme.error
                    )
                },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words
                ),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = genre,
                onValueChange = {
                    genre = it
                    if (genreError) genreError = false
                },
                label = { Text(text = "Genre") },
                isError = genreError,
                supportingText = {
                    if (genreError) Text(
                        text = stringResource(R.string.genre_kosong),
                        color = MaterialTheme.colorScheme.error
                    )
                },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words
                ),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = rating,
                onValueChange = {
                    rating = it
                    if (ratingError) ratingError = false
                },
                label = { Text(text = "Rating") },
                isError = ratingError,
                supportingText = {
                    if (ratingError) Text(
                        text = stringResource(R.string.rating_kosong),
                        color = MaterialTheme.colorScheme.error
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (id != null && showDialog) {
            DisplayAlertDialog(
                onDismissRequest = {
                    showDialog = false
                },
                onConfirmation = {
                    showDialog = false
                    viewModel.deleteById(id)
                    navController.popBackStack()
                }
            )
        }
    }
}