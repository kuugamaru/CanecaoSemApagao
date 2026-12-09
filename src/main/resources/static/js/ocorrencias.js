
const API_URL = "/api/ocorrencias";

document.addEventListener("DOMContentLoaded", () => {
    carregarOcorrencias();

    document.getElementById("formOcorrencia")
        .addEventListener("submit", salvarOcorrencia);

    document.getElementById("btnCancelar")
        .addEventListener("click", limparFormulario);
});

async function respostaOuErro(resp) {
    if (!resp.ok) {
        throw new Error(
            `Erro HTTP ${resp.status}: ${await resp.text()}`
        );
    }

    return resp;
}

async function salvarOcorrencia(event) {
    event.preventDefault();

    const id = document.getElementById("id").value;

    const dados = {
        descricao: document.getElementById("descricao").value,
        categoria: document.getElementById("categoria").value,
        endereco: document.getElementById("endereco").value,
        status: document.getElementById("status").value
    };

    try {
        const url = id
            ? `${API_URL}/${id}`
            : API_URL;

        const metodo = id ? "PUT" : "POST";

        const resp = await respostaOuErro(
            await fetch(url, {
                method: metodo,
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(dados)
            })
        );

        mostrarMensagem(
            id
                ? "Ocorrência atualizada com sucesso!"
                : "Ocorrência cadastrada com sucesso!",
            "sucesso"
        );

        limparFormulario();
        await carregarOcorrencias();

    } catch (erro) {
        mostrarMensagem("Erro ao salvar: " + erro.message, "erro");
    }
}

async function carregarOcorrencias() {
    try {
        const resp = await respostaOuErro(
            await fetch(API_URL)
        );

        const ocorrencias = await resp.json();

        const tbody = document.getElementById("tabelaOcorrencias");

        tbody.replaceChildren();

        ocorrencias.forEach(o => {
            const tr = document.createElement("tr");

            const valores = [
                o.id,
                o.descricao,
                o.categoria,
                o.endereco,
                o.status
            ];

            valores.forEach(valor => {
                const td = document.createElement("td");
                td.textContent = valor ?? "";
                tr.appendChild(td);
            });

            const tdAcoes = document.createElement("td");

            const btnEditar = document.createElement("button");
            btnEditar.textContent = "Editar";
            btnEditar.type = "button";
            btnEditar.className = "btn-editar";
            btnEditar.addEventListener("click", () => {
                editarOcorrencia(o.id);
            });

            const btnExcluir = document.createElement("button");
            btnExcluir.textContent = "Excluir";
            btnExcluir.type = "button";
            btnExcluir.className = "btn-excluir";
            btnExcluir.addEventListener("click", () => {
                excluirOcorrencia(o.id);
            });

            tdAcoes.append(btnEditar, btnExcluir);
            tr.appendChild(tdAcoes);

            tbody.appendChild(tr);
        });

        mostrarMensagem("", "erro");

    } catch (erro) {
        mostrarMensagem(
            "Erro ao carregar ocorrências: " + erro.message,
            "erro"
        );
    }
}

async function editarOcorrencia(id) {
    try {
        const resp = await respostaOuErro(
            await fetch(`${API_URL}/${id}`)
        );

        const o = await resp.json();

        document.getElementById("id").value = o.id;
        document.getElementById("descricao").value = o.descricao;
        document.getElementById("categoria").value = o.categoria;
        document.getElementById("endereco").value = o.endereco;
        document.getElementById("status").value = o.status;

        document.getElementById("btnEnviar").textContent =
            "Atualizar ocorrência";

        document.getElementById("btnCancelar").hidden = false;

        document.getElementById("descricao").focus();

    } catch (erro) {
        mostrarMensagem(
            "Erro ao carregar ocorrência: " + erro.message,
            "erro"
        );
    }
}

async function excluirOcorrencia(id) {
    const confirmar = confirm(
        "Tem certeza de que deseja excluir esta ocorrência?"
    );

    if (!confirmar) return;

    try {
        await respostaOuErro(
            await fetch(`${API_URL}/${id}`, {
                method: "DELETE"
            })
        );

        mostrarMensagem(
            "Ocorrência excluída com sucesso!",
            "sucesso"
        );

        await carregarOcorrencias();

    } catch (erro) {
        mostrarMensagem(
            "Erro ao excluir: " + erro.message,
            "erro"
        );
    }
}

function limparFormulario() {
    document.getElementById("formOcorrencia").reset();

    document.getElementById("id").value = "";

    document.getElementById("btnEnviar").textContent =
        "Cadastrar ocorrência";

    document.getElementById("btnCancelar").hidden = true;
}

function mostrarMensagem(mensagem, tipo) {
    const elemento = document.getElementById(
        tipo === "erro" ? "mensagemErro" : "mensagemSucesso"
    );

    elemento.textContent = mensagem;
}
