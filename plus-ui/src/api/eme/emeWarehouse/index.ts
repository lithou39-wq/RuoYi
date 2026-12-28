import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeWarehouseVO, EmeWarehouseForm, EmeWarehouseQuery } from '@/api/eme/emeWarehouse/types';

/**
 * 查询应急物资仓库列表
 * @param query
 * @returns {*}
 */

export const listEmeWarehouse = (query?: EmeWarehouseQuery): AxiosPromise<EmeWarehouseVO[]> => {
  return request({
    url: '/eme/emeWarehouse/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询所有应急物资仓库列表
 * @param query
 * @returns {*}
 */

export const listAllEmeWarehouse = (query?: EmeWarehouseQuery): AxiosPromise<EmeWarehouseVO[]> => {
  return request({
    url: '/eme/emeWarehouse/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急物资仓库详细
 * @param id
 */
export const getEmeWarehouse = (id: string | number): AxiosPromise<EmeWarehouseVO> => {
  return request({
    url: '/eme/emeWarehouse/' + id,
    method: 'get'
  });
};

/**
 * 新增应急物资仓库
 * @param data
 */
export const addEmeWarehouse = (data: EmeWarehouseForm) => {
  return request({
    url: '/eme/emeWarehouse',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急物资仓库
 * @param data
 */
export const updateEmeWarehouse = (data: EmeWarehouseForm) => {
  return request({
    url: '/eme/emeWarehouse',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急物资仓库
 * @param id
 */
export const delEmeWarehouse = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeWarehouse/' + id,
    method: 'delete'
  });
};
