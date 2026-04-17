package com.example.aplicativofapet.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.aplicativofapet.models.*
import com.example.aplicativofapet.repository.FirestoreRepository
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ProductCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("products", Product::class.java) }
    GenericCrudScreen(
        title = "Produtos",
        repository = repository,
        onBack = onBack,
        itemContent = { product ->
            Text("Nome: ${product.name}", style = MaterialTheme.typography.titleMedium)
            Text("Categoria: ${product.category}")
            Text("Quantidade: ${product.quantity}")
            Text("Preço: R$ ${product.price}")
        },
        editForm = { product, onSave, onDismiss ->
            ProductDialog(product, onSave, onDismiss)
        }
    )
}

@Composable
fun ProductDialog(product: Product?, onSave: (Product) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(product?.name ?: "") }
    var category by remember { mutableStateOf(product?.category ?: "") }
    var quantity by remember { mutableStateOf(product?.quantity?.toString() ?: "") }
    var price by remember { mutableStateOf(product?.price?.toString() ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (product == null) "Novo Produto" else "Editar Produto", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome") })
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Categoria") })
                OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantidade") })
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Preço") })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Product(id = product?.id ?: "", name = name, category = category, quantity = quantity.toIntOrNull() ?: 0, price = price.toDoubleOrNull() ?: 0.0))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}

@Composable
fun PetCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("pets", Pet::class.java) }
    GenericCrudScreen(
        title = "Pets",
        repository = repository,
        onBack = onBack,
        itemContent = { pet ->
            Text("Nome: ${pet.name}", style = MaterialTheme.typography.titleMedium)
            Text("Raça: ${pet.breed}")
            Text("Espécie: ${pet.species}")
            Text("Idade: ${pet.age}")
        },
        editForm = { pet, onSave, onDismiss ->
            PetDialog(pet, onSave, onDismiss)
        }
    )
}

@Composable
fun PetDialog(pet: Pet?, onSave: (Pet) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(pet?.name ?: "") }
    var breed by remember { mutableStateOf(pet?.breed ?: "") }
    var species by remember { mutableStateOf(pet?.species ?: "") }
    var age by remember { mutableStateOf(pet?.age?.toString() ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (pet == null) "Novo Pet" else "Editar Pet", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome") })
                OutlinedTextField(value = breed, onValueChange = { breed = it }, label = { Text("Raça") })
                OutlinedTextField(value = species, onValueChange = { species = it }, label = { Text("Espécie") })
                OutlinedTextField(value = age, onValueChange = { age = it }, label = { Text("Idade") })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Pet(id = pet?.id ?: "", name = name, breed = breed, species = species, age = age.toIntOrNull() ?: 0))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}

@Composable
fun SaleCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("sales", Sale::class.java) }
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    GenericCrudScreen(
        title = "Vendas",
        repository = repository,
        onBack = onBack,
        itemContent = { sale ->
            Text("Produto: ${sale.productName}", style = MaterialTheme.typography.titleMedium)
            Text("Cliente: ${sale.customerName}")
            Text("Data: ${dateFormat.format(sale.date)}")
            Text("Quantidade: ${sale.quantity}")
            Text("Total: R$ ${sale.totalPrice}")
        },
        editForm = { sale, onSave, onDismiss ->
            SaleDialog(sale, onSave, onDismiss)
        }
    )
}

@Composable
fun SaleDialog(sale: Sale?, onSave: (Sale) -> Unit, onDismiss: () -> Unit) {
    var productName by remember { mutableStateOf(sale?.productName ?: "") }
    var customerName by remember { mutableStateOf(sale?.customerName ?: "") }
    var quantity by remember { mutableStateOf(sale?.quantity?.toString() ?: "") }
    var totalPrice by remember { mutableStateOf(sale?.totalPrice?.toString() ?: "") }
    val date = remember { sale?.date ?: Date() }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (sale == null) "Nova Venda" else "Editar Venda", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = productName, onValueChange = { productName = it }, label = { Text("Produto") })
                OutlinedTextField(value = customerName, onValueChange = { customerName = it }, label = { Text("Cliente") })
                OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantidade") })
                OutlinedTextField(value = totalPrice, onValueChange = { totalPrice = it }, label = { Text("Total") })
                Spacer(modifier = Modifier.height(8.dp))
                Text("Data: ${SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(date)}")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Sale(id = sale?.id ?: "", productName = productName, customerName = customerName, quantity = quantity.toIntOrNull() ?: 0, totalPrice = totalPrice.toDoubleOrNull() ?: 0.0, date = date))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}

@Composable
fun DonationCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("donations", Donation::class.java) }
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    GenericCrudScreen(
        title = "Doações",
        repository = repository,
        onBack = onBack,
        itemContent = { donation ->
            Text("Pet: ${donation.petName}", style = MaterialTheme.typography.titleMedium)
            Text("Doador: ${donation.donorName}")
            Text("Data: ${dateFormat.format(donation.date)}")
            Text("Valor: R$ ${donation.amount}")
        },
        editForm = { donation, onSave, onDismiss ->
            DonationDialog(donation, onSave, onDismiss)
        }
    )
}

@Composable
fun DonationDialog(donation: Donation?, onSave: (Donation) -> Unit, onDismiss: () -> Unit) {
    var petName by remember { mutableStateOf(donation?.petName ?: "") }
    var donorName by remember { mutableStateOf(donation?.donorName ?: "") }
    var amount by remember { mutableStateOf(donation?.amount?.toString() ?: "") }
    val date = remember { donation?.date ?: Date() }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (donation == null) "Nova Doação" else "Editar Doação", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = petName, onValueChange = { petName = it }, label = { Text("Nome do Pet") })
                OutlinedTextField(value = donorName, onValueChange = { donorName = it }, label = { Text("Nome do Doador") })
                OutlinedTextField(value = amount, onValueChange = { amount = it }, label = { Text("Valor") })
                Spacer(modifier = Modifier.height(8.dp))
                Text("Data: ${SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(date)}")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Donation(id = donation?.id ?: "", petName = petName, donorName = donorName, amount = amount.toDoubleOrNull() ?: 0.0, date = date))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}

@Composable
fun DeliveryCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("deliveries", Delivery::class.java) }
    GenericCrudScreen(
        title = "Entregas",
        repository = repository,
        onBack = onBack,
        itemContent = { delivery ->
            Text("Pedido ID: ${delivery.orderId}", style = MaterialTheme.typography.titleMedium)
            Text("Código Rastreio: ${delivery.trackingCode}")
            Text("Endereço: ${delivery.address}")
            Text("Status: ${delivery.status}")
        },
        editForm = { delivery, onSave, onDismiss ->
            DeliveryDialog(delivery, onSave, onDismiss)
        }
    )
}

@Composable
fun DeliveryDialog(delivery: Delivery?, onSave: (Delivery) -> Unit, onDismiss: () -> Unit) {
    var orderId by remember { mutableStateOf(delivery?.orderId ?: "") }
    var trackingCode by remember { mutableStateOf(delivery?.trackingCode ?: "") }
    var address by remember { mutableStateOf(delivery?.address ?: "") }
    var status by remember { mutableStateOf(delivery?.status ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (delivery == null) "Nova Entrega" else "Editar Entrega", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = orderId, onValueChange = { orderId = it }, label = { Text("ID do Pedido") })
                OutlinedTextField(value = trackingCode, onValueChange = { trackingCode = it }, label = { Text("Código de Rastreio") })
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Endereço") })
                OutlinedTextField(value = status, onValueChange = { status = it }, label = { Text("Status") })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Delivery(id = delivery?.id ?: "", orderId = orderId, trackingCode = trackingCode, address = address, status = status))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}

@Composable
fun PartnerCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("partners", Partner::class.java) }
    GenericCrudScreen(
        title = "Parceiros",
        repository = repository,
        onBack = onBack,
        itemContent = { partner ->
            Text("Nome: ${partner.name}", style = MaterialTheme.typography.titleMedium)
            Text("Endereço: ${partner.address}")
            Text("Tipo: ${partner.type}")
            Text("Contato: ${partner.contact}")
        },
        editForm = { partner, onSave, onDismiss ->
            PartnerDialog(partner, onSave, onDismiss)
        }
    )
}

@Composable
fun PartnerDialog(partner: Partner?, onSave: (Partner) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(partner?.name ?: "") }
    var address by remember { mutableStateOf(partner?.address ?: "") }
    var type by remember { mutableStateOf(partner?.type ?: "") }
    var contact by remember { mutableStateOf(partner?.contact ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (partner == null) "Novo Parceiro" else "Editar Parceiro", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome") })
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Endereço") })
                OutlinedTextField(value = type, onValueChange = { type = it }, label = { Text("Tipo") })
                OutlinedTextField(value = contact, onValueChange = { contact = it }, label = { Text("Contato") })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Partner(id = partner?.id ?: "", name = name, address = address, type = type, contact = contact))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}

@Composable
fun ServiceCrudScreen(onBack: () -> Unit) {
    val repository = remember { FirestoreRepository("services", Service::class.java) }
    GenericCrudScreen(
        title = "Serviços",
        repository = repository,
        onBack = onBack,
        itemContent = { service ->
            Text("Nome: ${service.name}", style = MaterialTheme.typography.titleMedium)
            Text("Categoria: ${service.category}")
            Text("Preço: R$ ${service.price}")
            Text("Duração: ${service.durationMinutes} min")
        },
        editForm = { service, onSave, onDismiss ->
            ServiceDialog(service, onSave, onDismiss)
        }
    )
}

@Composable
fun ServiceDialog(service: Service?, onSave: (Service) -> Unit, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(service?.name ?: "") }
    var category by remember { mutableStateOf(service?.category ?: "") }
    var price by remember { mutableStateOf(service?.price?.toString() ?: "") }
    var duration by remember { mutableStateOf(service?.durationMinutes?.toString() ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if (service == null) "Novo Serviço" else "Editar Serviço", style = MaterialTheme.typography.headlineSmall)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome") })
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Categoria") })
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Preço") })
                OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duração (min)") })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Button(onClick = {
                        onSave(Service(id = service?.id ?: "", name = name, category = category, price = price.toDoubleOrNull() ?: 0.0, durationMinutes = duration.toIntOrNull() ?: 0))
                    }) { Text("Salvar") }
                }
            }
        }
    }
}
