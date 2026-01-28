const API_URL = 'http://localhost:8080/api/carros';

// --- READ (Listar) ---
async function listarCarros() {
    try {
        const resposta = await fetch(API_URL);
        const carros = await resposta.json();
        
        const tbody = document.querySelector('#tabelaCarros tbody');
        tbody.innerHTML = ''; // Limpa a tabela antes de recarregar

        carros.forEach(carro => {
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${carro.id}</td>
                <td>${carro.modelo}</td>
                <td>${carro.marca}</td>
                <td>${carro.ano}</td>
                <td class="actions">
                    <button class="btn-edit" onclick="prepararEdicao(${carro.id}, '${carro.modelo}', '${carro.marca}', ${carro.ano})">Editar</button>
                    <button class="btn-delete" onclick="deletarCarro(${carro.id})">Excluir</button>
                </td>
            `;
            tbody.appendChild(tr);
        });
    } catch (erro) {
        console.error('Erro ao listar:', erro);
        alert('Erro ao conectar com a API. Verifique se o backend Java está rodando.');
    }
}

// --- CREATE & UPDATE (Salvar) ---
async function salvarCarro() {
    const id = document.getElementById('carroId').value;
    const modelo = document.getElementById('modelo').value;
    const marca = document.getElementById('marca').value;
    const ano = document.getElementById('ano').value;

    if (!modelo || !marca || !ano) {
        alert("Preencha todos os campos!");
        return;
    }

    const carro = { modelo, marca, ano };
    
    // Se tem ID, é Edição (PUT). Se não tem, é Criação (POST).
    const metodo = id ? 'PUT' : 'POST';
    const url = id ? `${API_URL}/${id}` : API_URL;

    try {
        const resposta = await fetch(url, {
            method: metodo,
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(carro)
        });

        if (resposta.ok) {
            alert('Operação realizada com sucesso!');
            limparFormulario();
            listarCarros();
        } else {
            alert('Erro ao salvar. Verifique o console.');
        }
    } catch (erro) {
        console.error('Erro:', erro);
    }
}

// --- DELETE (Excluir) ---
async function deletarCarro(id) {
    if (confirm('Tem certeza que deseja excluir este carro?')) {
        try {
            const resposta = await fetch(`${API_URL}/${id}`, {
                method: 'DELETE'
            });

            if (resposta.ok) {
                listarCarros();
            } else {
                alert('Erro ao excluir.');
            }
        } catch (erro) {
            console.error('Erro:', erro);
        }
    }
}

// --- Funções Auxiliares ---

function prepararEdicao(id, modelo, marca, ano) {
    document.getElementById('carroId').value = id;
    document.getElementById('modelo').value = modelo;
    document.getElementById('marca').value = marca;
    document.getElementById('ano').value = ano;
    
    // Mostra o botão cancelar
    document.getElementById('btnCancel').style.display = 'inline-block';
}

function limparFormulario() {
    document.getElementById('carroId').value = '';
    document.getElementById('modelo').value = '';
    document.getElementById('marca').value = '';
    document.getElementById('ano').value = '';
    
    // Esconde o botão cancelar
    document.getElementById('btnCancel').style.display = 'none';
}

// Inicializa a lista ao carregar a página
listarCarros();