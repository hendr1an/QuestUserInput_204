package com.example.inputpengguna.ui.theme

import android.widget.Button
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp

@Composable
fun FormDataDiri(modifier: Modifier
){

    var textNama by remember { mutableStateOf(value = "")}
    var textTlpn by remember { mutableStateOf(value = "")}
    var textAlm by remember { mutableStateOf(value = "")}

    var nama by remember { mutableStateOf(value = "")}
    var alamat by remember { mutableStateOf(value = "")}
    var jenis by remember { mutableStateOf(value = "")}

    val gender:List<String> = listOf("Laki-Laki", "Perempuan")

    // 'Column' dimulai setelah semua variabel didefinisikan
    Column(modifier = Modifier.padding(top = 50.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally) {

        OutlinedTextField(
            value = textNama,
            singleLine = true,
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.width(width = 250.dp),
            label = { Text("Nama Lengkap") }
        )

    }

    // (Asumsi ini ada di dalam 'Column' utama Anda)

    // Row luar ini menampung "Laki-Laki" dan "Perempuan" secara horizontal
    Row(
        // Anda mungkin ingin mengatur lebar atau padding di sini
        // modifier = Modifier.width(250.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {

        // 'forEach' dieksekusi DI DALAM blok konten Row
        gender.forEach { item ->

            // Row dalam ini mengelompokkan (Tombol Radio + Teks Label)
            Row(
                modifier = Modifier
                    .selectable(
                        selected = (textJk == item), // Konsisten pakai 'textJk'
                        onClick = { textJk = item }
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (textJk == item), // Konsisten pakai 'textJk'
                    onClick = { textJk = item }
                )


                Text(
                    text = item,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        gender.forEach { item ->
            Row(
                modifier = Modifier.selectable(

                    selected = (textJk == item),
                    onClick = { textJk = item }
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {


                RadioButton(
                    selected = textJk == item,
                    onClick = { textJk = item }
                )
                Text(text = item)

            }
        }
    }

    OutlinedTextField(
        value = textAlamat,
        singleLine = true,
        modifier = Modifier.width(width = 250.dp),
        label = { Text(text = "Alamat Lengkap") },
        onValueChange = { textAlamat = it }
    )

    HorizontalDivider(
        modifier = Modifier.padding(
            bottom = dimensionResource(id = R.dimen.padding_medium),
            top = dimensionResource(id = R.dimen.padding_medium)
        ),
        thickness = dimensionResource(id = R.dimen.divider_tipis),
        color = Color.DarkGray
    )

    Button(
        modifier = Modifier.fillMaxWidth(1f),
        // the button is enabled when the user makes a selection
        enabled = textAlamat.isNotEmpty(),
        onClick = {
            nama = textNama
            jenis = textJK
            alamat = textAlamat
        }
    ) {
        Text(stringResource(R.string.submit))
    }

    HorizontalDivider(
        modifier = Modifier.padding(bottom = dimensionResource(R.dimen.padding_medium), top = dimensionResource(
            id = R.dimen.padding_medium
        )),
        thickness = dimensionResource(R.dimen.divider_tipis),
        color = Color.DarkGray
    )

    ElevatedCard (
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Black),
        modifier = Modifier
            .height(100.dp)
            .width(300.dp)
    )

    {
        Column (modifier = Modifier.padding(horizontal = 5.dp, vertical = 15.dp),){
            Text(text = "Nama   : "+nama, color = Color.White )
            Text(text = "Gender : "+jenis, color = Color.White )
            Text(text = "Alamat : "+alamat, color = Color.White)
        }
    }

