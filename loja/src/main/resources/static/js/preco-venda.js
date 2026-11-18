const seletorProduto = document.getElementById("produto");
const campoValorUnitario = document.getElementById("valor-unitario");

if (seletorProduto && campoValorUnitario) {
  const atualizarValorUnitario = () => {
    const preco = seletorProduto.selectedOptions[0]?.dataset.preco;
    campoValorUnitario.value = preco ?? "";
  };

  seletorProduto.addEventListener("change", atualizarValorUnitario);
  atualizarValorUnitario();
}
