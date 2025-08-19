function buscarDados() {
    return fetch("https://jsonplaceholder.typicode.com/posts/1")
        .then(res => res.json());
}

buscarDados().then(resultado => {
    console.log(resultado.title);
});