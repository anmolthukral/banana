        setupChat();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                setupChat();
            } else {
                Toast.makeText(this, "Permissions required for Bluetooth", Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }

    private void setupChat() {
        ListView mConversationView = findViewById(R.id.list_chat);
        mConversationArrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
