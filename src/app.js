const path = require("path");
const fs = require("fs");
const express = require("express");
const cors = require("cors");
const morgan = require("morgan");
const swaggerUi = require("swagger-ui-express");

const { pool } = require("./db");

const authRoutes = require("./routes/auth");
const { validateEntraJwt } = require("./middleware/validateEntraJwt");
const userRoutes = require("./routes/users");
const clientRoutes = require("./routes/clients");
const contractRoutes = require("./routes/contracts");
const auditRoutes = require("./routes/audit");
const empresasRoutes = require("./routes/empresas");
const rolesRoutes = require("./routes/roles");
const empresaUsuariosRoutes = require("./routes/empresa_usuarios");
const metricasRoutes = require("./routes/metricas");

const app = express();

app.use(cors());
app.use(express.json());
app.use(morgan("dev"));

const uploadsDir = path.join(__dirname, "..", "uploads", "contracts");
fs.mkdirSync(uploadsDir, { recursive: true });

// Ruta pública de autenticación y documentación
app.use("/autenticacion", authRoutes);

// Rutas protegidas que exigen el Token JWT de Microsoft Entra ID
app.use("/usuarios", validateEntraJwt, userRoutes);
app.use("/clientes", validateEntraJwt, clientRoutes);
app.use("/contratos", validateEntraJwt, contractRoutes);
app.use("/auditoria", validateEntraJwt, auditRoutes);
app.use("/empresas", validateEntraJwt, empresasRoutes);
app.use("/roles", validateEntraJwt, rolesRoutes);
app.use("/empresa-usuarios", validateEntraJwt, empresaUsuariosRoutes);
app.use("/metricas", validateEntraJwt, metricasRoutes);

const openapi = require("./openapi.json");
app.use("/docs", swaggerUi.serve, swaggerUi.setup(openapi));
app.get("/openapi.json", (req, res) => {
  res.json(openapi);
});

app.use("/files/contracts", express.static(uploadsDir));

app.get("/", (req, res) => {
  res.json({ name: "Atlas", status: "ok" });
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
  console.log(`Atlas API escuchando en puerto ${PORT}`);
});