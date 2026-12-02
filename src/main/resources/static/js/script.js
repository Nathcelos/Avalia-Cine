
$(document).ready(function () {

    const API_FILMES = 'http://localhost:8080/filmes';
    const API_ANALISES = 'http://localhost:8080/filmes/analises';


    // FILMES


    // Carregar filmes da API
    function carregarFilmes() {
        if ($('#tabelaFilmes').length === 0) {
            return;
        }

        $.ajax({
            url: API_FILMES,
            method: 'GET',

            success: function (data) {
                $('#tabelaFilmes tbody').empty();

                data.forEach(function (filme) {

                    let titulo = $('<input>')
                        .attr('type', 'text')
                        .val(filme.titulo)
                        .blur(function () {
                            atualizarFilme(filme.id, {
                                titulo: $(this).val()
                            });
                        });

                    let sinopse = $('<input>')
                        .attr('type', 'text')
                        .val(filme.sinopse)
                        .blur(function () {
                            atualizarFilme(filme.id, {
                                sinopse: $(this).val()
                            });
                        });

                    let genero = $('<input>')
                        .attr('type', 'text')
                        .val(filme.genero)
                        .blur(function () {
                            atualizarFilme(filme.id, {
                                genero: $(this).val()
                            });
                        });

                    let ano = $('<input>')
                        .attr('type', 'number')
                        .val(filme.anoLancamento)
                        .blur(function () {
                            atualizarFilme(filme.id, {
                                anoLancamento: Number($(this).val())
                            });
                        });

                    // Link para abrir os detalhes do filme
                    let detalhes = $('<a>')
                        .attr('href', '/detalhesFilme/' + filme.id)
                        .text('Detalhes');

                    // Montar linha da tabela
                    let linha = $('<tr>')
                        .append($('<td>').text(filme.id))
                        .append($('<td>').append(titulo))
                        .append($('<td>').append(sinopse))
                        .append($('<td>').append(genero))
                        .append($('<td>').append(ano))
                        .append($('<td>').append(detalhes));

                    $('#tabelaFilmes tbody').append(linha);
                });
            },

            error: function () {
                alert('Não foi possível carregar os filmes da API.');
            }
        });
    }

    // Cadastrar filme
    function cadastrarFilme(filme) {
        $.ajax({
            url: API_FILMES,
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(filme),

            success: function () {
                alert('Filme cadastrado com sucesso!');

                $('#formCriarFilme')[0].reset();

                carregarFilmes();
            },

            error: function () {
                alert('Não foi possível cadastrar o filme.');
            }
        });
    }

    // Enviar formulário de cadastro de filme
    $('#formCriarFilme').submit(function (event) {
        event.preventDefault();

        let filme = {
            titulo: $('#titulo').val(),
            sinopse: $('#sinopse').val(),
            genero: $('#genero').val(),
            anoLancamento: Number($('#anoLancamento').val())
        };

        if (!filme.titulo || !filme.sinopse ||
            !filme.genero || !filme.anoLancamento) {

            alert('Preencha todos os campos do filme.');
            return;
        }

        cadastrarFilme(filme);
    });

    // Atualizar filme
    function atualizarFilme(id, dados) {
        $.ajax({
            url: API_FILMES + '/' + id,
            method: 'PUT',
            contentType: 'application/json',
            data: JSON.stringify(dados),

            success: function () {
                // Não recarrega a tabela para evitar perder o foco
                // enquanto o usuário estiver editando outros campos.
            },

            error: function () {
                alert('Não foi possível atualizar o filme.');
            }
        });
    }



    // ANÁLISES
    

    // Carregar análises da API
    function carregarAnalises() {
        if ($('#tabelaAnalises').length === 0) {
            return;
        }

        $.ajax({
            url: API_ANALISES,
            method: 'GET',

            success: function (data) {
                $('#tabelaAnalises tbody').empty();

                data.forEach(function (analise) {

                    let filme = $('<input>')
                        .attr('type', 'text')
                        .val(analise.filme)
                        .blur(function () {
                            atualizarAnalise(analise.id, {
                                filme: $(this).val()
                            });
                        });

                    let texto = $('<input>')
                        .attr('type', 'text')
                        .val(analise.analise)
                        .blur(function () {
                            atualizarAnalise(analise.id, {
                                analise: $(this).val()
                            });
                        });

                    let nota = $('<input>')
                        .attr('type', 'number')
                        .attr('step', '0.1')
                        .val(analise.nota)
                        .blur(function () {
                            atualizarAnalise(analise.id, {
                                nota: Number($(this).val())
                            });
                        });

                    let excluir = $('<button>')
                        .attr('type', 'button')
                        .text('Excluir')
                        .click(function () {
                            deletarAnalise(analise.id);
                        });

                    let linha = $('<tr>')
                        .append($('<td>').text(analise.id))
                        .append($('<td>').append(filme))
                        .append($('<td>').append(texto))
                        .append($('<td>').append(nota))
                        .append($('<td>').append(excluir));

                    $('#tabelaAnalises tbody').append(linha);
                });
            },

            error: function () {
                alert('Não foi possível carregar as análises da API.');
            }
        });
    }

    // Cadastrar análise
    function cadastrarAnalise(analise) {
        $.ajax({
            url: API_ANALISES,
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(analise),

            success: function () {
                alert('Análise cadastrada com sucesso!');

                $('#formCriarAnalise')[0].reset();

                carregarAnalises();
            },

            error: function () {
                alert('Não foi possível cadastrar a análise.');
            }
        });
    }

    // Enviar formulário de cadastro de análise
    $('#formCriarAnalise').submit(function (event) {
        event.preventDefault();

        let analise = {
            filme: $('#filmeAnalise').val(),
            analise: $('#textoAnalise').val(),
            nota: Number($('#notaAnalise').val())
        };

        if (!analise.filme || !analise.analise ||
            !$('#notaAnalise').val()) {

            alert('Preencha todos os campos da análise.');
            return;
        }

        cadastrarAnalise(analise);
    });

    // Atualizar análise
    function atualizarAnalise(id, dados) {
        $.ajax({
            url: API_ANALISES + '/' + id,
            method: 'PUT',
            contentType: 'application/json',
            data: JSON.stringify(dados),

            success: function () {
                // Atualização realizada.
            },

            error: function () {
                alert('Não foi possível atualizar a análise.');
            }
        });
    }

    // Excluir análise
    function deletarAnalise(id) {
        if (!confirm('Deseja realmente excluir esta análise?')) {
            return;
        }

        $.ajax({
            url: API_ANALISES + '/' + id,
            method: 'DELETE',

            success: function () {
                alert('Análise excluída com sucesso!');

                carregarAnalises();
            },

            error: function () {
                alert('Não foi possível excluir a análise.');
            }
        });
    }
    
    
    
    // DETALHES DO FILME
    
    

function carregarDetalhesFilme() {

    // Verifica se estamos na página de detalhes
    if ($('#idFilme').length === 0) {
        return;
    }

    // Pega o ID enviado pelo Controller
    let idFilme = $('#idFilme').val();

    $.ajax({
        url: API_FILMES + '/' + idFilme,
        method: 'GET',

        success: function (filme) {

            // Preenche os dados do filme
            $('#tituloFilme').text(filme.titulo);
            $('#sinopseFilme').text(filme.sinopse);
            $('#generoFilme').text(filme.genero);
            $('#anoLancamentoFilme').text(filme.anoLancamento);

            // Preenche o campo oculto com o título do filme
            $('#filmeAnalise').val(filme.titulo);

            // Carrega as análises desse filme
            carregarAnalisesDoFilme(filme.titulo);
        },

        error: function () {
            $('#tituloFilme').text('Filme não encontrado.');
            $('#sinopseFilme').text('');
            $('#generoFilme').text('');
            $('#anoLancamentoFilme').text('');

            $('#listaAnalises').html(
                '<p>Não foi possível carregar os dados do filme.</p>'
            );
        }
    });
}


// Carregar somente as análises do filme selecionado
function carregarAnalisesDoFilme(tituloFilme) {

    $.ajax({
        url: API_ANALISES,
        method: 'GET',

        success: function (data) {

            $('#listaAnalises').empty();

            let analisesFilme = data.filter(function (analise) {
                return analise.filme === tituloFilme;
            });

            if (analisesFilme.length === 0) {
                $('#listaAnalises').html(
                    '<p>Este filme ainda não possui análises. Seja o primeiro!</p>'
                );
                return;
            }

            analisesFilme.forEach(function (analise) {

                let card = $('<div>').addClass('analise-card');

                card.append(
                    $('<h3>').text('Nota: ' + analise.nota + '/10')
                );

                card.append(
                    $('<p>').text(analise.analise)
                );

                $('#listaAnalises').append(card);
            });
        },

        error: function () {
            $('#listaAnalises').html(
                '<p>Não foi possível carregar as análises.</p>'
            );
        }
    });
}


    // CARREGAMENTO INICIAL

    carregarFilmes();
    carregarAnalises();
    carregarDetalhesFilme();

});
