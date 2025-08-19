public class Codigo2 {
	public static void main(String[] args) {
		String[] produtos = {"Xuxu", "Melão", "Goiaba", "Maçã"};
		double[] precos = {4.99, 2.99, 1.99, 3.99};

		for (int i = 0; i < produtos.length - 1; i++) {
			for (int j = 0; j < produtos.length - i - 1; j++) {
				if (produtos[j].compareTo(produtos[j + 1]) > 0) {
					String tempProduto = produtos[j];
					produtos[j] = produtos[j + 1];
					produtos[j + 1] = tempProduto;

					double tempPreco = precos[j];
					precos[j] = precos[j + 1];
					precos[j + 1] = tempPreco;
				}
			}
		}

		for (int i = 0; i < produtos.length; i++) {
			System.out.println(produtos[i] + ": " + precos[i]);
		}
	}
}