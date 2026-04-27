package com.example.cloudmusiclite.ui.profile

import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.cloudmusiclite.R
import com.example.cloudmusiclite.data.model.Song
import com.example.cloudmusiclite.data.remote.ApiClient
import com.example.cloudmusiclite.data.remote.VersionResponse
import com.example.cloudmusiclite.data.repo.MusicRepository
import com.example.cloudmusiclite.databinding.FragmentProfileBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProfileFragment : Fragment(R.layout.fragment_profile) {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProfileBinding.bind(view)

        binding.btnScanLocal.setOnClickListener {
            val songs = scanLocalMp3()
            binding.listLocalMusic.adapter =
                ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, songs.map { it.title })
        }

        val favorites = MusicRepository(requireContext()).getFavorites()
        if (favorites.isNotEmpty()) {
            binding.tvProfile.text = "昵称：云村用户  | 收藏 ${favorites.size} 首"
        }

        ApiClient.api.version().enqueue(object : Callback<VersionResponse> {
            override fun onResponse(call: Call<VersionResponse>, response: Response<VersionResponse>) {
                _binding?.tvVersion?.text = "版本：${response.body()?.version ?: "1.0.0"}"
            }

            override fun onFailure(call: Call<VersionResponse>, t: Throwable) = Unit
        })
    }

    private fun scanLocalMp3(): List<Song> {
        val result = mutableListOf<Song>()
        val projection = arrayOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST
        )
        val selection = "${MediaStore.Audio.Media.IS_MUSIC} != 0"
        val cursor = requireContext().contentResolver.query(
            MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
            projection,
            selection,
            null,
            null
        )
        cursor?.use {
            val idCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val titleCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
            val artistCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
            while (it.moveToNext()) {
                result += Song(
                    id = it.getLong(idCol).toInt(),
                    title = it.getString(titleCol) ?: "未知歌曲",
                    artist = it.getString(artistCol) ?: "未知歌手",
                    duration = 0,
                    coverUrl = "",
                    streamUrl = ""
                )
            }
        }
        return result
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
