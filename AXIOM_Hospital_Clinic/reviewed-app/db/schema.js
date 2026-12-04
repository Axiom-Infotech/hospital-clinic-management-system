import {sqliteTable,integer,text} from 'drizzle-orm/sqlite-core';
export const reviewState=sqliteTable('review_state',{id:integer('id').primaryKey(),version:integer('version').notNull().default(1),state:text('state').notNull()});
export const sessions=sqliteTable('review_sessions',{tokenHash:text('token_hash').primaryKey(),userId:integer('user_id').notNull(),expires:integer('expires').notNull()});
