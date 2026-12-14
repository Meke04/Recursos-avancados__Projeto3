//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    List<Livro> livros = new ArrayList<Livro>();
    List<Usuario> usuarios = new ArrayList<Usuario>();
    List<LivrosEmprestados> livrosEmprestados = new ArrayList<LivrosEmprestados>();
    Biblioteca biblioteca = new Biblioteca(livros, usuarios, livrosEmprestados);

    int i = 1;
    System.out.println("Bem vindo a Biblioteca.");
    while (i != 10) {

        i = menu(i);

        biblioteca = opcao(i, biblioteca);


    }

}

public static int menu(int i) {

    System.out.println("Para acessar a opção desejada digite o numero correspondente.");
    System.out.println("1_ Cadastrar livro.");
    System.out.println("2_ Cadastrar usuário.");
    System.out.println("3_ Listar livros.");
    System.out.println("4_ Listar usuários.");
    System.out.println("5_ Buscar livro pelo autor.");
    System.out.println("6_ Ordernar livro por ano.");
    System.out.println("7_ Mostrar livros emprestados.");
    System.out.println("8_ Emprestar livro.");
    System.out.println("9_ Devolver livro.");
    System.out.println("10_ Sair do sistema.");

    Scanner scanner = new Scanner(System.in);
    i = scanner.nextInt();
    scanner.nextLine();

    if (i > 10 || i < 0) {
        System.out.println("Valor invalido.");
        i = menu(i);
    } else if (i == 10) {
        return 0;
    }

    return i;

}

public static Biblioteca opcao(int i, Biblioteca biblioteca) {

    if (i == 1) {
        return cadastrarLivro(biblioteca);
    } else if (i == 2) {
        return cadastrarUsuario(biblioteca);
    } else if (i == 3) {
        listarLivros(biblioteca);
    } else if (i == 4) {
        listarUsuarios(biblioteca);
    } else if (i == 5) {
        buscarLivrosPorAutor(biblioteca);
    } else if (i == 6) {
        ordenarLivroPorAno(biblioteca);
    } else if (i == 7) {
        mostrarLivrosEmprestados(biblioteca);
    } else if (i == 8) {
        return emprestarLivro(biblioteca);
    } else if (i == 9) {
        return devolverLivro(biblioteca);
    }

    return biblioteca;
}

public static Biblioteca devolverLivro(Biblioteca biblioteca) {

    List<LivrosEmprestados> livrosEmprestados = biblioteca.getLivrosEmprestados();
    Stream<LivrosEmprestados> livrosEmprestadosStream = biblioteca.getStreamLivrosEmprestados();
    Stream<LivrosEmprestados> livrosEmprestadosStream2 = biblioteca.getStreamLivrosEmprestados();
    Scanner scanner = new Scanner(System.in);
    int i = 1;

    while (i != 0) {
        System.out.println("Digite o titulo do livro: ");
        System.out.println("3_ Voltar");
        String titulo = scanner.nextLine();

        if (titulo.equals("3")) {
            return biblioteca;
        }

        if (livrosEmprestados.isEmpty()) {

            System.out.println("Nenhum livro foi emprestado.");
            return biblioteca;

        } else {

            Optional<LivrosEmprestados> le = livrosEmprestadosStream.filter(l -> l.getLivro().getTitulo().equals(titulo)).findFirst();

            if (le.isEmpty()) {
                System.out.println("Nenhum livro com esse titulo foi encontrado.");
            } else {
                LivrosEmprestados livroE = le.get();

                List<LivrosEmprestados> livrosEmprestadosAtualizada = livrosEmprestadosStream2.filter(l -> !l.equals(livroE)).collect(Collectors.toUnmodifiableList());
                biblioteca.setLivrosEmprestados(livrosEmprestadosAtualizada);
                System.out.println("Livro devoldido.");
                System.out.println();
                i = 0;
            }

        }

    }

    return biblioteca;
}

public static Biblioteca emprestarLivro(Biblioteca biblioteca) {

    Scanner scanner = new Scanner(System.in);
    Stream<LivrosEmprestados> livrosEmprestadosStream = biblioteca.getStreamLivrosEmprestados();
    Stream<Livro> livroStream = biblioteca.getStreamLivros();
    Stream<Usuario> usuarioStream = biblioteca.getStreamUsuarios();
    List<LivrosEmprestados> livrosEmprestados = biblioteca.getLivrosEmprestados();
    int i = 1;
    int j = 1;

    while (i != 0) {
        System.out.println("Digite o seu email: ");
        System.out.println("3_ Voltar");
        String email = scanner.nextLine();
        System.out.println();

        if (email.equals("3")) {
            return biblioteca;
        }

        Optional<Usuario> usuario = usuarioStream.filter(e -> e.getEmail().equals(email)).findFirst();

        if (usuario.isEmpty()) {
            System.out.println("Email invalido. ");
        } else {

            Usuario u = usuario.get();

            while (j != 0) {

                System.out.println("Digite o nome do livro: ");
                System.out.println("3_ Voltar");
                String nome = scanner.nextLine();

                if (nome.equals("3")) {
                    return biblioteca;
                }

                Optional<Livro> livro = livroStream.filter(n -> n.getTitulo().equals(nome)).findFirst();

                if (livro.isEmpty()) {
                    System.out.println("Nenhum livro com esse nome foi encontrado.");
                } else {

                    Livro l = livro.get();

                    livrosEmprestados.add(new LivrosEmprestados(l, u));
                    biblioteca.setLivrosEmprestados(livrosEmprestados);
                    System.out.println("Livro emprestado com sucesso.");
                    System.out.println();

                    i = 0;
                    j = 0;

                }

            }

        }

    }

    return biblioteca;

}

public static void mostrarLivrosEmprestados(Biblioteca biblioteca) {

    List<LivrosEmprestados> livrosEmprestados = biblioteca.getLivrosEmprestados();

    if (livrosEmprestados.isEmpty()) {
        System.out.println("Nenhum livro foi emprestado.");
    } else {
        for (LivrosEmprestados l : livrosEmprestados) {
            System.out.println(l);
        }
    }

}

public static void ordenarLivroPorAno(Biblioteca biblioteca) {

    Stream<Livro> livros = biblioteca.getStreamLivros();
    List<Livro> livrosOrdenados = livros.sorted(Comparator.comparing(Livro::getAnoDePublicacao)).collect(Collectors.toUnmodifiableList());

    if (livrosOrdenados.isEmpty()) {
        System.out.println("Não foi possivel ordenar pois não existe nenhum livro cadastrado.");
    } else {
        for (Livro livro : livrosOrdenados) {
            System.out.println(livro);
        }
    }

}

public static void buscarLivrosPorAutor(Biblioteca biblioteca) {

    Scanner scanner = new Scanner(System.in);
    Stream<Livro> livros = biblioteca.getStreamLivros();

    System.out.println("Digite o nome do autor: ");
    String autor = scanner.nextLine();

    List<Livro> l = livros.filter(a -> a.getAutor().equals(autor)).collect(Collectors.toUnmodifiableList());

    if (l.isEmpty()) {
        System.out.println("Nenhum autor com esse nome foi encontrado.");
    } else {
        for (Livro livro : l) {
            System.out.println(livro);
        }
    }
}

public static void listarUsuarios(Biblioteca biblioteca) {

    List<Usuario> usuarios = biblioteca.getUsuarios();

    if (usuarios.isEmpty()) {
        System.out.println("Nenhum usuario registrado.");
    } else {
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

}

public static void listarLivros(Biblioteca biblioteca) {

    List<Livro> livros = biblioteca.getLivros();

    if (livros.isEmpty()) {
        System.out.println("Nenhum livro foi encontrado.");
    } else {
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

}

public static Biblioteca cadastrarUsuario(Biblioteca biblioteca) {

    Scanner scanner = new Scanner(System.in);
    List<Usuario> usuarios = biblioteca.getUsuarios();
    Stream<Usuario> u = biblioteca.getStreamUsuarios();

    System.out.println("Digite o nome de usuario:");
    String nome = scanner.nextLine();
    System.out.println();

    System.out.println("Digite o email:");
    String email = scanner.nextLine();
    System.out.println();

    if (u.anyMatch(e -> e.getEmail().equals(email))) {
        System.out.println("Email ja registrado: ");
    } else {
        usuarios.add(new Usuario(nome, email));
        biblioteca.setUsuarios(usuarios);
        System.out.println("Usuario cadastrado.");
        System.out.println();
    }

    return biblioteca;

}

public static Biblioteca cadastrarLivro(Biblioteca biblioteca) {

    Scanner scanner = new Scanner(System.in);
    Stream<Livro> B = biblioteca.getStreamLivros();
    List<Livro> livros = biblioteca.getLivros();

    System.out.println("Digite o titulo do livro:");
    String titulo = scanner.nextLine();
    System.out.println();
    System.out.println("Digite o nome do autor:");
    String autor = scanner.nextLine();
    System.out.println();
    System.out.println("Digite o ano em que foi publicado:");
    int ano = scanner.nextInt();
    scanner.nextLine();

    if (B.anyMatch(b -> b.getTitulo().equals(titulo))) {
        System.out.println("Livro ja esta cadastrado.");
    } else {
        livros.add(new Livro(titulo, autor, ano));
        biblioteca.setLivros(livros);
        System.out.println("Livro cadastrado com sucesso.");
        System.out.println();
    }
    return biblioteca;

}































