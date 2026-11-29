# jarの作り方(GitHub Actions)

1. このフォルダの「中身」をGitHubリポジトリの一番上の階層にアップロード
   (build.gradle と src が直接見える状態。soulreaperフォルダごと入れない)
2. .github/workflows/build.yml が無い場合は、同梱の build.yml の内容を
   Actions > set up a workflow yourself に貼って保存
3. Actionsタブで緑のチェックを待つ
4. 実行画面の一番下 Artifacts > soulreaper-jar をダウンロード(zipの中にjar)
5. jar と Fabric API(1.21.4用)を .minecraft/mods に入れる
