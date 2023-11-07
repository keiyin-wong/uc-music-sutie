## Production tests
- Backup existing dao/renewal.xml at another directory
- Run before_run_renewal.sql script
- Replace existing dao/renewal.xml with ProductionTest version
- Run daemon module and verify output
- If success, put renewal.xml back
