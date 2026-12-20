
import React, { useState, useEffect } from "react";
import "./App.css";

function App() {

  const [name, setName] = useState("");
  const [category, setCategory] = useState("");
  const [products, setProducts] = useState([]);

  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [total, setTotal] = useState(0);

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  // Automatically search when input changes
  useEffect(() => {

    const controller = new AbortController();

    const timer = setTimeout(async () => {

      try {
        setLoading(true);
        setError("");

        const params = new URLSearchParams({
          name: name.trim(),
          page: page,
          size: 10
        });

        if (category) {
          params.append("category", category);
        }

        const response = await fetch(
          `/api/products/search?${params.toString()}`,
          { signal: controller.signal }
        );

        if (!response.ok) {
          throw new Error("Unable to fetch products");
        }

        const data = await response.json();

        setProducts(data.content);
        setTotal(data.totalElements);
        setTotalPages(data.totalPages);

      } catch (err) {

        if (err.name !== "AbortError") {
          setError(err.message);
          setProducts([]);
        }

      } finally {

        if (!controller.signal.aborted) {
          setLoading(false);
        }
      }

    }, 300);

    // Cancel previous timer and API request
    return () => {
      clearTimeout(timer);
      controller.abort();
    };

  }, [name, category, page]);


  return (
    <div className="container">

      <h1>Product Search</h1>

      <div className="search-section">

        <input
          type="text"
          placeholder="Search product name"
          value={name}
          onChange={(e) => {
            setName(e.target.value);
            setPage(0);
          }}
        />

        <select
          value={category}
          onChange={(e) => {
            setCategory(e.target.value);
            setPage(0);
          }}
        >
          <option value="">All Categories</option>
          <option value="TOOLS">TOOLS</option>
          <option value="OFFICE">OFFICE</option>
          <option value="ELECTRONICS">ELECTRONICS</option>
        </select>

      </div>

      {loading && <p>Loading products...</p>}

      {error && <p className="error">{error}</p>}

      {!loading && !error && (
        <>

          <h3>Total Products: {total}</h3>

          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Product Name</th>
                <th>Category</th>
                <th>Price</th>
              </tr>
            </thead>

            <tbody>

              {products.map((product) => (
                <tr key={product.id}>
                  <td>{product.id}</td>
                  <td>{product.name}</td>
                  <td>{product.category}</td>
                  <td>${product.price.toFixed(2)}</td>
                </tr>
              ))}

            </tbody>
          </table>

          {products.length === 0 && (
            <p>No products found</p>
          )}

          <div className="pagination">

            <button
              disabled={page === 0 || loading}
              onClick={() => setPage(page - 1)}
            >
              Previous
            </button>

            <span>
              Page {totalPages === 0 ? 0 : page + 1}
              {" "}of {totalPages}
            </span>

            <button
              disabled={page >= totalPages - 1 || loading}
              onClick={() => setPage(page + 1)}
            >
              Next
            </button>

          </div>

        </>
      )}

    </div>
  );
}

export default App;
